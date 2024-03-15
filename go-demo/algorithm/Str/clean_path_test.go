package Str

import "testing"

func TestCleanPath(t *testing.T) {
	testcases := []struct {
		orig  string
		clean string
	}{
		{
			orig:  "./../../a/b/c/",
			clean: "../../a/b/c",
		},
		{
			orig:  "/a/b/c/../../d/./f",
			clean: "/a/d/f",
		},
		{
			orig:  "./a/b//c/d/../f",
			clean: "a/b/c/f",
		},
		{
			orig:  "../.././a/./b/../c/./d//f",
			clean: "../../a/c/d/f",
		},
		{
			orig:  "/../../a/b/c/../d/./f",
			clean: "/a/b/d/f",
		},
		{
			orig: "../a/b/c/../..",
			clean: "../a",
		},
		{
			orig: "../a/b/c/./../d/.",
			clean: "../a/b/d",
		},
		{
			orig: "/../../",
			clean: "/",
		},
		{
			orig: "/a/b/c/./../d/.",
			clean: "/a/b/d",
		},
		{
			orig: "//",
			clean: "/",
		},
		{
			orig: "/",
			clean: "/",
		},
	}
	for _, tc := range testcases {
		res := CleanPath(tc.orig)
		res2 := CleanPathII(tc.orig)
		res3 := CleanPathIII(tc.orig)
		if res != tc.clean {
			t.Fatalf("got %s, but want %s", res, tc.clean)
		}
		if res2 != tc.clean {
			t.Fatalf("got %s, but want %s", res2, tc.clean)
		}
		if res3 != tc.clean {
			t.Fatalf("orig %s, got %s, but want %s", tc.orig, res3, tc.clean)
		}
	}
}
