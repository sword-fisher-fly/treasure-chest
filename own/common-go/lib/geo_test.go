package lib

import (
	"math"
	"testing"
)

func TestGetLineHeading(t *testing.T) {
	units := []struct {
		sp, ep [2]float64
		wanted float64
	}{
		// 数据来源，图新地球4，map made in China, I'm fans
		// 东北
		{
			[2]float64{121.7969369355, 30.8830906232},
			[2]float64{121.7978674951, 30.8833648701},
			71.13,
		},
		// 东南
		{
			[2]float64{121.7974644459, 30.8828882180},
			[2]float64{121.7980129540, 30.8825838758},
			122.75,
		},
		// 西南
		{
			[2]float64{121.7982526515, 30.8821726740},
			[2]float64{121.7971090302, 30.8817327253},
			245.96,
		},
		// 西北
		{
			[2]float64{121.7984283024, 30.8818841685},
			[2]float64{121.7974131725, 30.8824479635},
			302.78,
		},
		// 正北,经度相同
		{
			[2]float64{121.7984283024, 30.8818841685},
			[2]float64{121.7984283024, 30.8833648701},
			0,
		},
		// 正东,维度相同
		{
			[2]float64{121.7969369355, 30.8828882180},
			[2]float64{121.7978674951, 30.8828882180},
			90,
		},
		// 正南,经度相同
		{
			[2]float64{121.7984283024, 30.8833648701},
			[2]float64{121.7984283024, 30.8818841685},
			180,
		},
		// 正西,维度相同
		{
			[2]float64{121.7978674951, 30.8828882180},
			[2]float64{121.7969369355, 30.8828882180},
			270,
		},
	}

	// 误差不超过1度
	const degreeDelta = 1.0
	for _, unit := range units {
		if degree := AngleToDegree(GetLineHeading(unit.sp, unit.ep)); math.Abs(degree-unit.wanted) >= degreeDelta {
			t.Errorf("uint (%+v) not equal, wanted=%f, ret=%f", unit, unit.wanted, degree)
		}
	}
}
