package algorithm.leetcode.medium.m;

public class MinimizeSum {

    /**
     * 2567. 修改两个元素的最小分数
     * 3 <= nums.length <= 10^5
     * 1 <= nums[i] <= 10^9
     */
    public int minimizeSum(int[] nums) {
        Integer firstMin = null;
        Integer secondMin = null;
        Integer thirdMin = null;
        Integer firstMax = null;
        Integer secondMax = null;
        Integer thirdMax = null;
        for (int num : nums) {
            if (firstMin == null) {
                firstMin = num;
            } else if (num <= firstMin) {
                thirdMin = secondMin;
                secondMin = firstMin;
                firstMin = num;
            } else if (secondMin == null) {
                secondMin = num;
            } else if (num <= secondMin) {
                thirdMin = secondMin;
                secondMin = num;
            } else if (thirdMin == null) {
                thirdMin = num;
            } else if (num < thirdMin) {
                thirdMin = num;
            }

            if (firstMax == null) {
                firstMax = num;
            } else if (num >= firstMax) {
                thirdMax = secondMax;
                secondMax = firstMax;
                firstMax = num;
            } else if (secondMax == null) {
                secondMax = num;
            } else if (num >= secondMax) {
                thirdMax = secondMax;
                secondMax = num;
            } else if (thirdMax == null) {
                thirdMax = num;
            } else if (num > thirdMax) {
                thirdMax = num;
            }
        }
        int m1 = firstMax - thirdMin;
        int m2 = secondMax - secondMin;
        int m3 = thirdMax - firstMin;
        return Math.min(m1, Math.min(m2, m3));
    }

    public static void main(String[] args) {
        MinimizeSum minimizeSum = new MinimizeSum();
        System.out.println(39 == minimizeSum.minimizeSum(new int[]{21,13,21,72,35,52,74}));
        System.out.println(0 == minimizeSum.minimizeSum(new int[]{1, 4, 3}));
        System.out.println(3 == minimizeSum.minimizeSum(new int[]{1,4,7,8,5}));
    }
}
