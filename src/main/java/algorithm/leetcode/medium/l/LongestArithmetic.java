package algorithm.leetcode.medium.l;

public class LongestArithmetic {

    /**
     * 3872. 替换最多一个元素后的最长等差子数组
     * 4 <= nums.length <= 10^5
     * 1 <= nums[i] <= 10^5
     */
    public int longestArithmetic(int[] nums) {
        Integer p1Diff = null;
        Integer p1Count = null;
        Integer p2Diff = null;
        Integer p2Count = null;
        Integer p3Diff = null;
        Integer p3Count = null;

        int currDiff = nums[1] - nums[0];
        int currCount = 1;
        int ans = 3;
        for (int i = 2; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];
            if (diff == currDiff) {
                currCount++;
                ans = Math.max(ans, currCount + 1);
            } else {
                p3Diff = p2Diff;
                p3Count = p2Count;
                p2Diff = p1Diff;
                p2Count = p1Count;
                p1Diff = currDiff;
                p1Count = currCount;
                currDiff = diff;
                currCount = 1;
            }
            if (p1Diff == null) {
                continue;
            }
            ans = Math.max(ans, currCount + 2);
            ans = Math.max(ans, p1Count + 2);
            if (p1Count > 1) {
                continue;
            }
            if (p2Diff == null) {
                continue;
            }
            if (p1Diff + currDiff == p2Diff * 2) {
                ans = Math.max(ans, p2Count + p1Count + currCount + 1);
            }
            if (p1Diff + p2Diff == currDiff * 2) {
                ans = Math.max(ans, p1Count + currCount + 2);
            }
            if (p3Diff == null) {
                continue;
            }
            if (currDiff != p3Diff) {
                continue;
            }
            if (p1Diff + p2Diff == p3Diff * 2) {
                ans = Math.max(ans, p3Count + p2Count + p1Count + currCount + 1);
            }
        }
        return ans;
    }

    public int longestArithmetic2(int[] nums) {
        Integer pre1SegStartIndex = null;
        Integer pre2SegStartIndex = null;
        Integer pre3SegStartIndex = null;
        int currSegStartIndex = 0;
        int length = nums.length;
        int ans = 3;
        for (int i = 2; i < length; i++) {
            if (nums[i] - nums[i - 1] != nums[currSegStartIndex + 1] - nums[currSegStartIndex]) {
                if (pre2SegStartIndex != null) {
                    pre3SegStartIndex = pre2SegStartIndex;
                }
                if (pre1SegStartIndex != null) {
                    pre2SegStartIndex = pre1SegStartIndex;
                }
                pre1SegStartIndex = currSegStartIndex;
                currSegStartIndex = i - 1;
            }
            ans = Math.max(ans, i - currSegStartIndex + 1);
            if (pre1SegStartIndex == null) {
                continue;
            }
            ans = Math.max(ans, i - currSegStartIndex + 2);
            if (currSegStartIndex - pre1SegStartIndex > 1) {
                ans = Math.max(ans, currSegStartIndex - pre1SegStartIndex + 2);
                continue;
            }
            if (pre2SegStartIndex == null) {
                continue;
            }
            if (pre3SegStartIndex == null) {
                if ((nums[pre2SegStartIndex + 1] - nums[pre2SegStartIndex]) * 2 == nums[i] - nums[pre1SegStartIndex]) {
                    ans = Math.max(ans, i - pre2SegStartIndex + 1);
                }
                if ((nums[i] - nums[i - 1]) * 2 == nums[currSegStartIndex] - nums[pre1SegStartIndex - 1]) {
                    ans = Math.max(ans, i - pre1SegStartIndex + 2);
                }
                continue;
            }
            if (pre1SegStartIndex - pre2SegStartIndex > 1) {
                continue;
            }
            int p3Diff = nums[pre3SegStartIndex + 1] - nums[pre3SegStartIndex];
            int currDiff = nums[i] - nums[currSegStartIndex];
            if (p3Diff != currDiff) {
                continue;
            }
            if (p3Diff * 2 == nums[currSegStartIndex] - nums[pre2SegStartIndex]) {
                ans = Math.max(ans, i - pre3SegStartIndex + 1);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        LongestArithmetic longestArithmetic = new LongestArithmetic();
        System.out.println(4 == longestArithmetic.longestArithmetic(
                new int[]{1,1,2,3}));
        System.out.println(4 == longestArithmetic.longestArithmetic(
                new int[]{1,1,3,4}));
        System.out.println(4 == longestArithmetic.longestArithmetic(
                new int[]{79734,13414,52866,11223,46264,42963}));

        System.out.println(4 == longestArithmetic.longestArithmetic(
                new int[]{9,7,5,8,11,1,-1}));
        System.out.println(6 == longestArithmetic.longestArithmetic(
                new int[]{9,7,5,10,1,-1}));
        System.out.println(3 == longestArithmetic.longestArithmetic(
                new int[]{1,2,6,7}));
        System.out.println(5 == longestArithmetic.longestArithmetic(
                new int[]{9,7,5,10,1}));
    }
}
