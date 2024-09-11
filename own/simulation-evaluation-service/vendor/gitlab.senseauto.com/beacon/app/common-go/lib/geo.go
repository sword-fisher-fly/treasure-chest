package lib

import (
	"fmt"
	"math"

	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
)

// Precision 定义距离误差的数据类型
type Precision float64

// 定义距离误差
const (
	Precision20m  Precision = 20  // 距离精确到20m以内
	Precision50m  Precision = 50  // 距离精确到50m以内
	Precision100m Precision = 100 // 距离精确到100m以内
)

// IsSamePositions 判断两个经纬度位置，是否近似相等，参数precision为距离误差
func IsSamePositions(srcPos *common_api.Position, dstPos *common_api.Position, precision Precision) bool {
	// 通过两个位置的距离判断两者位置是否近似相等
	return GetDistance(srcPos, dstPos) <= float64(precision)
}

// GetDistance 计算两个经纬度位置的距离（单位：米）
func GetDistance(src *common_api.Position, dst *common_api.Position) float64 {
	R := 6371000.0                               // Radius of the earth in m
	dLat := deg2rad(dst.Latitude - src.Latitude) // deg2rad below
	dLon := deg2rad(dst.Longitude - src.Longitude)
	a := math.Sin(dLat/2)*math.Sin(dLat/2) +
		math.Cos(deg2rad(src.Latitude))*math.Cos(deg2rad(dst.Latitude))*math.Sin(dLon/2)*math.Sin(dLon/2)
	c := 2 * math.Atan2(math.Sqrt(a), math.Sqrt(1-a))
	d := R * c // Distance in m

	return d
}

func deg2rad(deg float64) float64 {
	return deg * (math.Pi / 180)
}

// CheckLocationAndSpeed 检查位置坐标、速度的合理性
func CheckLocationAndSpeed(
	lng, lat float64,
	coordinateRangeList []CoordinateRange,
	deviceID uint64,
	speed, speedByFrame float64,
	filterConfig FilterConfig,
) error {
	if err := CheckLocation(lng, lat, coordinateRangeList); err != nil {
		return err
	}

	return CheckSpeed(deviceID, speed, speedByFrame, filterConfig)
}

// CoordinateRange 坐标位置合法区域
type CoordinateRange struct {
	MinLongitude float64 `mapstructure:"min_longitude"`
	MaxLongitude float64 `mapstructure:"max_longitude"`
	MinLatitude  float64 `mapstructure:"min_latitude"`
	MaxLatitude  float64 `mapstructure:"max_latitude"`
}

// CheckLocation 检查坐标位置是否超出合理区域
func CheckLocation(lng, lat float64, coordinateRangeList []CoordinateRange) error {
	outOfRange := true

	// 遍历坐标位置合理区域列表
	for _, coordinateRange := range coordinateRangeList {
		if lng >= coordinateRange.MinLongitude && lng <= coordinateRange.MaxLongitude &&
			lat >= coordinateRange.MinLatitude && lat <= coordinateRange.MaxLatitude {
			outOfRange = false
			break
		}
	}

	if outOfRange {
		return fmt.Errorf("lng=%v, lat=%v, out of range", lng, lat)
	}

	return nil
}

type FilterConfig struct {
	MinSpeedLimit       float64 `mapstructure:"min_speed_limit"`
	MaxSpeedLimit       float64 `mapstructure:"max_speed_limit"`       // 速度限制 0-33.34m/s (0-120km/h)
	StillSpeedThreshold float64 `mapstructure:"still_speed_threshold"` // 允许误差情况下的静止速度临界值 0.1
	StillSpeedLimit     float64 `mapstructure:"still_speed_limit"`     // 临近静止状态下，定位速度允许存在误差的最大值 1.0
	MaxSpeedFactor      float64 `mapstructure:"max_speed_factor"`      // 非静止状态下，定位速度与实际速度最大误差倍数 2.1
}

// CheckSpeed 检查车辆速度是否超出合理区间
func CheckSpeed(deviceID uint64, speed, speedByFrame float64, filterConfig FilterConfig) error {
	if speedByFrame > filterConfig.MaxSpeedLimit || speedByFrame < filterConfig.MinSpeedLimit {
		return fmt.Errorf("id=%v, speed=%v, speedByFrame=%v > %vkm/h", deviceID, speed, speedByFrame, filterConfig.MaxSpeedLimit)
	}

	if speed < filterConfig.StillSpeedThreshold && speedByFrame > filterConfig.StillSpeedLimit {
		return fmt.Errorf("id=%v, speed=%v, speedByFrame=%v > %vm/s", deviceID, speed, speedByFrame, filterConfig.StillSpeedLimit)
	}

	if speed >= filterConfig.StillSpeedThreshold && speedByFrame > filterConfig.MaxSpeedFactor*speed {
		return fmt.Errorf("id=%v, speed=%v, speedByFrame=%v > %v*speed", deviceID, speed, speedByFrame, filterConfig.MaxSpeedFactor)
	}

	return nil
}

// GetLineHeading 获取线段的方向角(弧角) sp->ep，与正北的夹角
func GetLineHeading(sp, ep [2]float64) float64 {
	var (
		pi   = math.Pi
		lat1 = sp[1] * pi / 180
		lon1 = sp[0] * pi / 180
		lat2 = ep[1] * pi / 180
		lon2 = ep[0] * pi / 180
	)

	dLon := lon2 - lon1
	y := math.Sin(dLon) * math.Cos(lat2)
	x := math.Cos(lat1)*math.Sin(lat2) - math.Sin(lat1)*math.Cos(lat2)*math.Cos(dLon)

	return math.Atan2(y, x)
}

// AngleToDegree 弧度转角度
func AngleToDegree(angle float64) float64 {
	ret := angle * 180 / math.Pi
	// convert bearing to a compass heading (between 0 and 360 degrees)
	if ret < 0 {
		ret += 360
	}

	return ret
}
