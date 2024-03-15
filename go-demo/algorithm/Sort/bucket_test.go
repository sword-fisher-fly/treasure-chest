package Sort

import (
	"reflect"
	"testing"
)

func TestBucket(t *testing.T) {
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
		{},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := Bucket(tt.args.arr); !reflect.DeepEqual(got, tt.want) {
				t.Errorf("Bucket() = %v, want %v", got, tt.want)
			}
		})
	}
}
