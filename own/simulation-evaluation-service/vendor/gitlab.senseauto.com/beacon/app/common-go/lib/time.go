package lib

import (
	"log"
	"time"
)

func ToMilliSeconds(v time.Time) int64 {
	return v.UnixNano() / 1e6
}

func FromMilliSeconds(v int64) time.Time {
	return time.Unix(0, v*1e6)
}

func Track(msg string) (string, time.Time) {
	return msg, time.Now()
}

func TrackDuration(msg string, start time.Time) {
	log.Printf("%v: %v\n", msg, time.Since(start))
}

func TodayDate(timeZone string) (time.Time, error) {
	location, err := time.LoadLocation(timeZone)
	if err != nil {
		return time.Time{}, err
	}

	return TimeToDate(time.Now(), location), nil
}

// TimeToDate 将srcTime转换为指定时区的当天0点
func TimeToDate(srcTime time.Time, location *time.Location) time.Time {
	// 将srcTime转换为指定时区的当天0点
	t := srcTime.In(location)
	y, m, d := t.Date()
	timeDay := time.Date(y, m, d, 0, 0, 0, 0, location)

	return timeDay
}
