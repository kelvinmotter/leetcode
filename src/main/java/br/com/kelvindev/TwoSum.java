package br.com.kelvindev;

import br.com.kelvindev.record.TwoSumInput;

public class TwoSum {
    public int[] solve(TwoSumInput input) {
        int[] nums = input.nums();
        int target = input.target();
        var map = new java.util.HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            int complemento = target - nums[i];
            if (map.containsKey(complemento)) {
                return new int[]{map.get(complemento), i};
            }
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("Nenhuma solução encontrada");
    }
}

