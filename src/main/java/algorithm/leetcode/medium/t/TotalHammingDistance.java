package algorithm.leetcode.medium.t;

public class TotalHammingDistance {

    public int totalHammingDistance(int[] nums) {
        int length = nums.length;
        int res = 0;
        for (int i = 0; i < length; i++) {
            for (int j = i + 1; j < length; j++) {
                res += Integer.bitCount(nums[i] ^ nums[j]);
            }
        }
        return res;
    }

}
