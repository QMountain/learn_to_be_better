package algorithm.leetcode.easy.m;

public class MaxLength {

    /**
     * 3411. 最长乘积等价子数组
     * 2 <= nums.length <= 100
     * 1 <= nums[i] <= 10
     */
    public int maxLength(int[] nums) {
        int res = 2;
        int prodVal = 1;
        int n = nums.length;
        int start = 0, end = 0;

        while (end < n) {
            while (gcd(prodVal, nums[end]) > 1) {
                prodVal /= nums[start];
                start++;
            }
            prodVal *= nums[end];
            res = Math.max(res, end - start + 1);
            end++;
        }
        return res;
    }

    private int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num1;
            num1 = num2;
            num2 = temp % num2;
        }
        return num1;
    }

    public static void main(String[] args) {
        MaxLength maxLength = new MaxLength();
        System.out.println(2 == maxLength.maxLength(new int[]{2, 6}));
        System.out.println(5 == maxLength.maxLength(new int[]{1, 2, 1, 2, 1, 1, 1}));
        System.out.println(3 == maxLength.maxLength(new int[]{2,3,4,5,6}));
        System.out.println(5 == maxLength.maxLength(new int[]{1,2,3,1,4,5,1}));
    }
}
