package osg

import (
	"fmt"
	"net/url"
	"testing"
	"time"
)

func TestSignObject(t *testing.T) {
	signedRst := signObject("GET", "chenjiebucket2", "20190910-3ce644b5-020a580ae00408-00000020-0000e8d8", 1568871610, "bbb")
	wanted := "QTX84PKG9MKFpB5ab1abWc1dV+g="

	t.Log(signedRst)

	if signedRst != wanted {
		t.Errorf("sign object get wrong result, result=%s, wanted=%s", signedRst, wanted)
	}
}

func TestSignURL(t *testing.T) {
	var (
		bucket = "mec_traffic_image"
		object = "20221214-73da7ec9-008622474a7661-0b06e168-000672f0"
		signAK = "qvR6DcuXAcegJNxi3fUoRivD"
		signSK = "W1J8x7tnnyZEjYsgz0asPk9P"
	)

	expiredUnix := time.Now().Add(time.Hour * 2).Unix()
	signedRst := signObject("GET", bucket, object, expiredUnix, signSK)
	rawURL := fmt.Sprintf("/%s/%s?signature=%s&expires=%d&access_key=%s",
		bucket, object, signedRst, expiredUnix, signAK)
	parsedURL, err := url.Parse(rawURL)

	if err != nil {
		t.Error("url parse error", err)
		return
	}

	wholeURL := fmt.Sprintf("https://10.165.61.58:30443/components/osg-default/_%s", parsedURL.String())
	kongURL := fmt.Sprintf("https://kong-openapi.ingress:8443/components/osg-default/_%s", parsedURL.String())

	t.Log(parsedURL.String())
	t.Log(wholeURL)
	t.Log(kongURL)
}
