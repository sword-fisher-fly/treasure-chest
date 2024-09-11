package genid

import (
	"context"
	"fmt"
	"net"
	"time"

	"github.com/sony/sonyflake"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

var _sf *sonyflake.Sonyflake

// Setup 初始化id生成器
func Setup(ctx context.Context, strIP string) {
	logger := cmlog.Extract(ctx)

	var st sonyflake.Settings
	st.StartTime = time.Date(2021, 3, 11, 0, 0, 0, 0, time.UTC)

	// 如果传入strIP，就使用自定义的machine id方法
	if strIP != "" {
		logger.Info(fmt.Sprintf("pod ip is %v", strIP))

		st.MachineID = func() (uint16, error) {
			ip := net.ParseIP(strIP)
			if ip == nil {
				return 0, fmt.Errorf("pod ip is invalid")
			}

			ipV4 := ip.To4()
			if ipV4 == nil {
				return 0, fmt.Errorf("pod ip is invalid")
			}

			return uint16(ipV4[2])<<8 + uint16(ipV4[3]), nil
		}
	}

	_sf = sonyflake.NewSonyflake(st)
	if _sf == nil {
		logger.Panic("id generator not created")
	}
}

// NextID 生成一个新的id
func NextID() (uint64, error) {
	return _sf.NextID()
}
