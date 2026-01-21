package br.com.kelvindev.record;

import java.util.Arrays;

public record TwoSumInput(int[] nums, int target) {
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TwoSumInput other)) return false;
        return target == other.target && Arrays.equals(nums, other.nums);
    }

    @Override
    public int hashCode() {
        return 31 * Arrays.hashCode(nums) + Integer.hashCode(target);
    }

    @Override
    public String toString() {
        return "TwoSumInput{nums=" + Arrays.toString(nums) + ", target=" + target + "}";
    }
}

