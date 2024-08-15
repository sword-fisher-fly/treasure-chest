package lib

import (
	"testing"
)

func TestPointCastToLine(t *testing.T) {
	units := []struct {
		x      [2]float64
		y      [2]float64
		m      [2]float64
		wanted [2]float64
	}{
		{[2]float64{0, 0}, [2]float64{5, 0}, [2]float64{1, 1}, [2]float64{1, 0}},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{5, 5}, [2]float64{0, 5}},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{0, -5}, [2]float64{0, -5}},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{5, 10}, [2]float64{0, 10}},
	}

	for _, unit := range units {
		if ret := PointCastToLine(unit.x, unit.y, unit.m); ret[0] != unit.wanted[0] || ret[1] != unit.wanted[1] {
			t.Errorf("not equal, wanted=%f, ret=%f", unit.wanted, ret)
		}
	}
}

func BenchmarkPointCastToLine(b *testing.B) {
	for i := 0; i < b.N; i++ {
		PointCastToLine([2]float64{0, 0}, [2]float64{5, 0}, [2]float64{1, 1})
	}
}

func TestPointCastToLineLen(t *testing.T) {
	units := []struct {
		x      [2]float64
		y      [2]float64
		m      [2]float64
		wanted float64
	}{
		{[2]float64{0, 0}, [2]float64{5, 0}, [2]float64{1, 5}, 5},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{5, 5}, 5},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{0, -5}, 0},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{5, 10}, 5},
	}

	for _, unit := range units {
		if ret := PointCastToLineLen(unit.x, unit.y, unit.m); ret != unit.wanted {
			t.Errorf("not equal, wanted=%f, ret=%f", unit.wanted, ret)
		}
	}
}

func TestPointToLineLen(t *testing.T) {
	units := []struct {
		x      [2]float64
		y      [2]float64
		m      [2]float64
		wanted float64
	}{
		{[2]float64{0, 0}, [2]float64{5, 0}, [2]float64{1, 5}, 5},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{5, 5}, 5},
		{[2]float64{0, 0}, [2]float64{0, 5}, [2]float64{0, -5}, 5},
		{[2]float64{0, 0}, [2]float64{0, 3}, [2]float64{4, 6}, 5},
	}

	const delta float64 = 1e-6
	for _, unit := range units {
		if ret := PointToLineLen(unit.x, unit.y, unit.m); ret-unit.wanted > delta {
			t.Errorf("uint (%v) not equal, wanted=%f, ret=%f", unit, unit.wanted, ret)
		}
	}
}

func BenchmarkPointToLineLen(b *testing.B) {
	for i := 0; i < b.N; i++ {
		PointToLineLen([2]float64{0, 0}, [2]float64{5, 0}, [2]float64{1, 1})
	}
}

func TestInPolygon(t *testing.T) {
	verts := [][2]float64{{2, 1}, {8, 1}, {8, 6}, {6, 6}, {6, 3}, {4, 3}, {4, 5}, {2, 5}}
	units := []struct {
		input  [2]float64
		result bool
	}{
		{[2]float64{5, 4}, false},
		{[2]float64{6, 6}, true},
		{[2]float64{6, 5}, true},
		{[2]float64{7, 4}, true},
		{[2]float64{8, 4}, true},
		{[2]float64{3, 3}, true},
		{[2]float64{4, 3}, true},
	}

	for _, unit := range units {
		if InPolygon(unit.input[0], unit.input[1], verts) != unit.result {
			t.Errorf("unit not equal wanted, %v", unit)
		}
	}
}
