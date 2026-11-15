package algorithm.leetcode.medium.n;

public class NumOfSubarrays {

    /**
     * 1524. 和为奇数的子数组数目
     * 1 <= arr.length <= 10^5
     * 1 <= arr[i] <= 100
     */
    public int numOfSubarrays(int[] arr) {
        int length = arr.length;
        int ans = 0;
        int mod = (int)1e9 + 7;
        int preSumOdd = arr[0] % 2;
        ans += preSumOdd;
        for (int i = 1; i < length; i++) {
            if (arr[i] % 2 == 1) {
                int next = i - preSumOdd + 1;
                ans += next % mod;
                preSumOdd = next;
            } else {
                ans += preSumOdd;
            }
            ans %= mod;
        }
        return ans;
    }

    public static void main(String[] args) {
        NumOfSubarrays numOfSubarrays = new NumOfSubarrays();
        System.out.println(16 == numOfSubarrays.numOfSubarrays(new int[]{1,2,3,4,5,6,7}));
        System.out.println(0 == numOfSubarrays.numOfSubarrays(new int[]{2, 4, 6}));
        System.out.println(4 == numOfSubarrays.numOfSubarrays(new int[]{1, 3, 5}));
    }
}
