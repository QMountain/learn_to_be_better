package algorithm.leetcode.easy.m;

import java.util.List;

public class MinimumSumSubarray {

    /**
     * 3364. 最小正和子数组
     * 1 <= nums.length <= 100
     * 1 <= l <= r <= nums.length
     * -1000 <= nums[i] <= 1000
     */
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int ans = -1;
        int size = nums.size();
        for (int i = 0; i < size - l + 1; i++) {
            int pre = 0;
            for (int j = i; j < i + l - 1 && j < size; j++) {
                pre += nums.get(j);
            }
            for (int j = i + l - 1; j < i + r && j < size; j++) {
                pre += nums.get(j);
                if (pre > 0) {
                    if (ans == -1) {
                        ans = pre;
                    } else {
                        ans = Math.min(pre, ans);
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        MinimumSumSubarray minimumSumSubarray = new MinimumSumSubarray();
        System.out.println(1 == minimumSumSubarray.minimumSumSubarray(
                List.of(3, -2, 1, 4), 2, 3));
    }
}
