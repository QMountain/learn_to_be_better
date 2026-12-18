package algorithm.leetcode.hard.m;

import java.util.Arrays;

public class MinimumCost {

    /**
     * 3500. 将数组分割为子数组的最小代价
     * 1 <= nums.length <= 1000
     * cost.length == nums.length
     * 1 <= nums[i], cost[i] <= 1000
     * 1 <= k <= 1000
     */
    public long minimumCost(int[] nums, int[] cost, int k) {
        int length = nums.length;
        long[] numsPrefixSum = new long[length+1];
        long[] costPrefixSum = new long[length+1];
        for (int i = 0; i < length; i++) {
            numsPrefixSum[i + 1] = numsPrefixSum[i] + nums[i];
        }
        for (int i = 0; i < length; i++) {
            costPrefixSum[i + 1] = costPrefixSum[i] + cost[i];
        }
        long[] dp = new long[length+1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= length; i++) {
            for (int j = 0; j < i; j++) {
                long costPrefix = costPrefixSum[i] - costPrefixSum[j];
                long costSuffix = costPrefixSum[length] - costPrefixSum[j];
                long costL = (numsPrefixSum[i] * costPrefix) + (k * costSuffix);
                dp[i] = Math.min(dp[i], dp[j] + costL);
//                for (int l = 0; l < j; l++) {
//                    // j-1之前的元素，分成l+1组的最小代价 是dp[j-1][l]
//                    long costL = (numsPrefix + ((long) k * (l + 2))) * costPrefix;
//                    dp[i][l+1] = Math.min(dp[i][l+1], dp[j-1][l] + costL);
//                }
            }
        }
        return dp[length];
    }

    public static void main(String[] args) {
        MinimumCost mc = new MinimumCost();
        System.out.println(985 == mc.minimumCost(
                new int[]{1,2,3,4,5,6,7,8,9,10,
                        11,12,13,14,15,16,17,18,19,20},
                new int[]{1,1,1,1,1,1,1,1,1,1,
                        1,1,1,1,1,1,1,1,1,1}, 1));
        System.out.println(985 == mc.minimumCost(
                new int[]{4,8,5,1,14,2,2,12,1},
                new int[]{7,2,8,4,2,2,1,1,2}, 7));
        System.out.println(110 == mc.minimumCost(
                new int[]{3,1,4}, new int[]{4,6,6}, 1));
    }
}
