package symphony

import (
	crand "crypto/rand"
	"fmt"
	"io"
	"math/rand"

	"google.golang.org/protobuf/encoding/protojson"
	"google.golang.org/protobuf/proto"
)

var (
	randomLatitudeFlag   = false
	randomLongtitudeFlag = false
)

func generateRandomLatitude() float64 {
	// defer func() {
	// 	randomLatitudeFlag = !randomLatitudeFlag
	// }()

	// if randomLatitudeFlag {
	// 	return 90.0 * rand.Float64()
	// }

	// return -90.0 * rand.Float64()
	return 90.0 * rand.Float64()
}

/*
121.9215226	30.89070471
121.9189334	30.89542084
121.9201121	30.89269006
*/
func generateLocation() (float64, float64) {
	points := [][2]float64{
		{121.9215226, 30.89070471},
		{121.9189334, 30.89542084},
		{121.9201121, 30.89269006},
	}

	point := points[rand.Intn(3)]
	return point[0], point[1]
}

func generateRandomLongtitude() float64 {
	// defer func() {
	// 	randomLongtitudeFlag = !randomLongtitudeFlag
	// }()

	// if randomLatitudeFlag {
	// 	return 180.0 * rand.Float64()
	// }

	// return -180.0 * rand.Float64()

	return 180.0 * rand.Float64()
}

func generateMissionID() uint64 {
	return rand.Uint64()
}

func generateSessionID() uint64 {
	return rand.Uint64()
}

func generate32ByteUUID() string {
	return generateRandom(32)
}

func generateMecNo() uint64 {
	return rand.Uint64()
}

func getRandomBrand() string {
	return Brands[rand.Intn(len(Brands))]
}

func getRandomPlateNum() string {
	return PlateNums[rand.Intn(len(PlateNums))]
}

// GenerateRandom generates random string.
func generateRandom(n int) string {
	b := make([]byte, 2*n)
	_, _ = io.ReadFull(crand.Reader, b)
	return fmt.Sprintf("%x", b)[:n]
}

func Unmarshal(b []byte, m proto.Message) error {
	opts := protojson.UnmarshalOptions{AllowPartial: true, DiscardUnknown: true}
	return opts.Unmarshal(b, m)
}

func Marshal(m proto.Message) ([]byte, error) {
	return protojson.Marshal(m)
}
