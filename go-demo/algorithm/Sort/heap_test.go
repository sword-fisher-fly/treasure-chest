package Sort

import (
	"reflect"
	"testing"
)

func TestHeap(t *testing.T) {
	type args struct {
		arr []int
	}
	tests := []struct {
		name string
		args args
		want []int
	}{
		// TODO: Add test cases.
		{
			name: "",
			args: args{
				arr: []int{},
			},
			want: []int{},
		},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := Heap(tt.args.arr); !reflect.DeepEqual(got, tt.want) {
				t.Errorf("Heap() = %v, want %v", got, tt.want)
			}
		})
	}
}
