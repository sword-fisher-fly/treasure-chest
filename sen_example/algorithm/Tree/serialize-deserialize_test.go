package Tree

import (
	"reflect"
	"testing"
)

/*
    1           1
   /             \
   2              2
  / \            /\
 3  4           3 4
              preOrder: 1,2,3,4
			   inOrder: 1,3,2,4
*/
func TestSerializeAndDeserializeTree(t *testing.T) {
	for _, tc := range []struct{
		data string
		expected string
	} {
		{
			data: "1,2,3,4,null",
			expected: "1,2,3,4",
		},
		{
			data: "1,2,null,3,4",
			expected: "1,2,null,3,4",
		},
		{
			data: "1,2,3,null,null,4,5",
			expected: "1,2,3,null,null,4,5",
		},
		{
			data: 	  "1,null,2,null,null,3,4",
			expected: "1,null,2,null,null,3,4",
		},
	}{
		root := Deserialize(tc.data)

		ret := Serialize(root)
		
		if !reflect.DeepEqual(ret, tc.expected) {
			preOrder := PreOrderTraverse(root)
			inOrder := InOrderTraverse(root)
			t.Logf("preOrder: %v, inOrder: %v", preOrder, inOrder)
			t.Fatalf("Failed to deserialize and serialize tree data, got %s, but want %s", ret, tc.expected)
		}
		t.Logf("Raw string: %s, after deserialize and serialize is %s", tc.data, ret)
	}

}
