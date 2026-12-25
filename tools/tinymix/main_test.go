package main

import "testing"

func TestVoiceControl(t *testing.T) {
	for _, v := range []string{"0", "1"} {
		var val elemValue
		if err := putIntegers(val.Value[:], 3, []string{v, "4294967295", "20"}); err != nil {
			t.Fatal(err)
		}
		if getLong(val.Value[:], 0) != int64(v[0]-'0') || uint32(getLong(val.Value[:], 1)) != 0xffffffff || getLong(val.Value[:], 2) != 20 {
			t.Fatal("voice control fields corrupted")
		}
		if err := putIntegers(val.Value[:], 3, []string{"42"}); err != nil || getLong(val.Value[:], 2) != 42 {
			t.Fatal("scalar broadcast")
		}
		for _, bad := range [][]string{{v, "20"}, {v, "x", "20"}} {
			if putIntegers(val.Value[:], 3, bad) == nil {
				t.Fatal("invalid control accepted")
			}
		}
	}
}
