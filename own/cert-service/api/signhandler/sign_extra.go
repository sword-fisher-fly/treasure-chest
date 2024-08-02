// Package signhandler provides the handlers for signers.
package signhandler

import (
	"encoding/hex"
	"encoding/json"
	"io/ioutil"
	"net/http"

	"github.com/cloudflare/cfssl/api"
	"github.com/cloudflare/cfssl/bundler"
	"github.com/cloudflare/cfssl/certdb"
	"github.com/cloudflare/cfssl/errors"
	"github.com/cloudflare/cfssl/helpers"
	"github.com/cloudflare/cfssl/log"
	"github.com/cloudflare/cfssl/ocsp"
	"github.com/cloudflare/cfssl/signer"
	stdocsp "golang.org/x/crypto/ocsp"
)

type HandlerExtra struct {
	dbAccessor certdb.Accessor
	signer     signer.Signer
	ocspSigner ocsp.Signer
	caPEM      string
	bundler    *bundler.Bundler
}

func NewHandlerFromSignerAndOCSPSigner(dbAccessor certdb.Accessor, signer signer.Signer, ocspSigner ocsp.Signer, caFile string) (h *api.HTTPHandler, err error) {
	policy := signer.Policy()
	if policy == nil {
		err = errors.New(errors.PolicyError, errors.InvalidPolicy)
		return
	}

	// Sign will only respond for profiles that have no auth provider.
	// So if all of the profiles require authentication, we return an error.
	haveUnauth := (policy.Default.Provider == nil)
	for _, profile := range policy.Profiles {
		haveUnauth = haveUnauth || (profile.Provider == nil)
	}

	if !haveUnauth {
		err = errors.New(errors.PolicyError, errors.InvalidPolicy)
		return
	}

	handler := &HandlerExtra{
		dbAccessor: dbAccessor,
		signer:     signer,
		ocspSigner: ocspSigner,
	}

	if err := handler.SetCAPem(caFile); err != nil {
		return nil, err
	}

	return &api.HTTPHandler{
		Handler: handler,
		Methods: []string{"POST"},
	}, nil
}

func (h *HandlerExtra) SetCAPem(caFile string) error {
	bs, err := ioutil.ReadFile(caFile)
	if err != nil {
		return err
	}

	h.caPEM = string(bs)

	return nil
}

func (h *HandlerExtra) GetCAPem() string {
	if h == nil {
		return ""
	}

	return h.caPEM
}

// SetBundler allows injecting an optional Bundler into the Handler.
func (h *HandlerExtra) SetBundler(caBundleFile, intBundleFile string) (err error) {
	h.bundler, err = bundler.NewBundler(caBundleFile, intBundleFile)
	return err
}

// Handle responds to requests for the CA to sign the certificate request
// present in the "certificate_request" parameter for the host named
// in the "hostname" parameter. The certificate should be PEM-encoded. If
// provided, subject information from the "subject" parameter will be used
// in place of the subject information from the CSR.
func (h *HandlerExtra) Handle(w http.ResponseWriter, r *http.Request) error {
	log.Info("signature request received")

	body, err := ioutil.ReadAll(r.Body)
	if err != nil {
		return err
	}
	r.Body.Close()

	var req jsonSignRequest

	err = json.Unmarshal(body, &req)
	if err != nil {
		return errors.NewBadRequestString("Unable to parse sign request")
	}

	signReq := jsonReqToTrue(req)

	if req.Request == "" {
		return errors.NewBadRequestString("missing parameter 'certificate_request'")
	}

	var cert []byte
	profile, err := signer.Profile(h.signer, req.Profile)
	if err != nil {
		return err
	}

	if profile.Provider != nil {
		log.Error("profile requires authentication")
		return errors.NewBadRequestString("authentication required")
	}

	cert, err = h.signer.Sign(signReq)
	if err != nil {
		log.Warningf("failed to sign request: %v", err)
		return err
	}

	if h.ocspSigner != nil {
		log.Debug("start ocspsinger recode")
		parsedCert, _ := helpers.ParseCertificatePEM(cert)
		ocspSignReq := ocsp.SignRequest{
			Certificate: parsedCert,
			Status:      "good",
		}

		resp, err := h.ocspSigner.Sign(ocspSignReq)
		if err != nil {
			return err
		}

		// We parse the OCSP response in order to get the next
		// update time/expiry time
		ocspParsed, err := stdocsp.ParseResponse(resp, nil)
		if err != nil {
			return err
		}

		ocspRecord := certdb.OCSPRecord{
			Serial: parsedCert.SerialNumber.String(),
			AKI:    hex.EncodeToString(parsedCert.AuthorityKeyId),
			Body:   string(resp),
			Expiry: ocspParsed.NextUpdate,
		}

		if err = h.dbAccessor.InsertOCSP(ocspRecord); err != nil {
			return err
		}
		log.Debug("wrote ocspsigner recode")
	}

	result := map[string]interface{}{"certificate": string(cert)}
	result["ca-bundle"] = h.GetCAPem()

	if req.Bundle {
		if h.bundler == nil {
			return api.SendResponseWithMessage(w, result, NoBundlerMessage,
				errors.New(errors.PolicyError, errors.InvalidRequest).ErrorCode)
		}

		bundle, err := h.bundler.BundleFromPEMorDER(cert, nil, bundler.Optimal, "")
		if err != nil {
			return err
		}

		result["bundle"] = bundle
	}
	log.Info("wrote response")
	return api.SendResponse(w, result)
}
