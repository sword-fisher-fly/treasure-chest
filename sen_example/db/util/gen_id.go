package util

import (
	"net"
	"time"

	"github.com/sony/sonyflake"
)

var (
	strIP = "127.0.0.1"
)

var _sf *sonyflake.Sonyflake

func init() {
	var st sonyflake.Settings
	st.StartTime = time.Date(2021, 3, 11, 0, 0, 0, 0, time.UTC)

	// 如果传入strIP，就使用自定义的machine id方法
	if strIP != "" {
		st.MachineID = func() (uint16, error) {
			ip := net.ParseIP(strIP)
			if ip == nil {
				panic("pod ip is invalid")
			}

			ipV4 := ip.To4()
			if ipV4 == nil {
				panic("pod ip is invalid")
			}

			return uint16(ipV4[2])<<8 + uint16(ipV4[3]), nil
		}
	}

	_sf = sonyflake.NewSonyflake(st)
	if _sf == nil {
		panic("id generator not created")
	}
}

func NextID() (uint64, error) {
	return _sf.NextID()
}
