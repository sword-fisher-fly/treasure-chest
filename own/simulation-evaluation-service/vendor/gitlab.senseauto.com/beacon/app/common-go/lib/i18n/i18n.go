package i18n

import (
	"context"
	"fmt"
	"strings"

	"github.com/BurntSushi/toml"
	"github.com/nicksnyder/go-i18n/v2/i18n"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	"golang.org/x/text/language"
	"google.golang.org/grpc/metadata"
)

var _bundle = i18n.NewBundle(language.English)

func InitI18nByFiles(paths []string) {
	_bundle.RegisterUnmarshalFunc("toml", toml.Unmarshal)

	for _, path := range paths {
		_bundle.MustLoadMessageFile(path)
	}
}

func InitI18nByFileBytes(contents map[string][]byte) {
	_bundle.RegisterUnmarshalFunc("toml", toml.Unmarshal)

	for path, bytes := range contents {
		_bundle.MustParseMessageFileBytes(bytes, path)
	}
}

// T 生成本地化的消息
func T(ctx context.Context, msgID string, args ...interface{}) string {
	strAcceptLangs := []string{}
	if md, ok := metadata.FromIncomingContext(ctx); ok {
		strAcceptLangs = md.Get(strings.ToLower(cmconstant.AcceptLanguage))
	}

	localizer := i18n.NewLocalizer(_bundle, strAcceptLangs...)

	msg, err := localizer.Localize(&i18n.LocalizeConfig{MessageID: msgID})
	if err != nil {
		return msgID
	}

	return fmt.Sprintf(msg, args...)
}
