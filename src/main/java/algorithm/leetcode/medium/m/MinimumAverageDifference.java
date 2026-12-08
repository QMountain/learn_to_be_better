package algorithm.leetcode.medium.m;

public class MinimumAverageDifference {

    /**
     * 2256. 最小平均差
     * 1 <= nums.length <= 10^5
     * 0 <= nums[i] <= 10^5
     */
    public int minimumAverageDifference(int[] nums) {
        int length = nums.length;
        long[] prefixSums = new long[length];
        prefixSums[0] = nums[0];
        for (int i = 1; i < length; i++) {
            prefixSums[i] = prefixSums[i - 1] + nums[i];
        }
        long ans = Long.MAX_VALUE;
        int index = 0;
        for (int i = 0; i < length; i++) {
            long avg1 = prefixSums[i] / (i + 1);
            long avg2 = i == length - 1 ? 0 : (prefixSums[length - 1] - prefixSums[i]) / (length - i - 1);
            long abs = Math.abs(avg1 - avg2);
            if (abs < ans) {
                ans = abs;
                index = i;
            }
        }
        return index;
    }

    public static void main(String[] args) {
        MinimumAverageDifference minimumAverageDifference = new MinimumAverageDifference();
        System.out.println(3 == minimumAverageDifference.minimumAverageDifference(
                new int[]{2, 5, 3, 9, 5, 3}));
        System.out.println(0 == minimumAverageDifference.minimumAverageDifference(
                new int[]{0}));
    }
}
