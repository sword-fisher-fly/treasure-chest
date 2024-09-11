package lib

import "math"

// PointCastToLine 点投射到线的坐标
func PointCastToLine(a, b, m [2]float64) [2]float64 {
	var (
		x1, y1 = a[0], a[1]
		x2, y2 = b[0], b[1]
		m1, m2 = m[0], m[1]
	)

	return [2]float64{
		(m1*(x2-x1)*(x2-x1) + m2*(y2-y1)*(x2-x1) + (x1*y2-x2*y1)*(y2-y1)) / ((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1)),
		(m1*(x2-x1)*(y2-y1) + m2*(y2-y1)*(y2-y1) + (x2*y1-x1*y2)*(x2-x1)) / ((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1)),
	}
}

// PointCastToLineLen 点到线的最短距离(投射)
func PointCastToLineLen(a, b, m [2]float64) float64 {
	var (
		x1, y1 = a[0], a[1]
		x2, y2 = b[0], b[1]
		m1, m2 = m[0], m[1]
	)

	return math.Abs((y2-y1)*m1-(x2-x1)*m2+x2*y1-y2*x1) / Distance(a, b)
}

// PointToLineLen 点到线段的最短距离，海伦公式
func PointToLineLen(a, b, m [2]float64) float64 {
	sa := Distance(a, b)
	sb := Distance(b, m)
	sc := Distance(a, m)

	if sb*sb >= (sc*sc + sa*sa) {
		return sc
	}

	if sc*sc >= (sb*sb + sa*sa) {
		return sb
	}

	l := (sa + sb + sc) / 2
	s := math.Sqrt(l * (l - sa) * (l - sb) * (l - sc))

	return 2 * s / sa
}

func Distance(a, b [2]float64) float64 {
	var (
		x1, y1 = a[0], a[1]
		x2, y2 = b[0], b[1]
	)

	return math.Sqrt(math.Pow(y2-y1, 2) + math.Pow(x2-x1, 2))
}

// InPolygon 射线法判断点是否在多边形内
func InPolygon(x, y float64, vertices [][2]float64) bool {
	sz := len(vertices)
	isIn := false

	for i := 0; i < sz; i++ {
		j := i - 1
		if i == 0 {
			j = sz - 1
		}

		vi := vertices[i]
		vj := vertices[j]

		xMin := vi[0]
		xMax := vj[0]

		if xMin > xMax {
			xMin, xMax = xMax, xMin
		}

		yMin := vi[1]
		yMax := vj[1]

		if yMin > yMax {
			yMin, yMax = yMax, yMin
		}

		// i//j//aixs_x
		if equal(vj[1], vi[1]) {
			if equal(y, vi[1]) && lessEqual(xMin, x) && lessEqual(x, xMax) {
				return true
			}

			continue
		}

		xt := (vj[0]-vi[0])*(y-vi[1])/(vj[1]-vi[1]) + vi[0]
		if equal(xt, x) && lessEqual(yMin, y) && lessEqual(y, yMax) {
			// on edge [vj,vi]
			return true
		}

		if less(x, xt) && lessEqual(yMin, y) && less(y, yMax) {
			isIn = !isIn
		}
	}

	return isIn
}

func equal(x float64, y float64) bool {
	v := x - y

	const delta float64 = 1e-6
	if v < delta && v > -delta {
		return true
	}

	return false
}

func less(x float64, y float64) bool {
	if equal(x, y) {
		return false
	}

	return x < y
}

func lessEqual(x float64, y float64) bool {
	if equal(x, y) {
		return true
	}

	return x < y
}
