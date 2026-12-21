package algorithm.leetcode.easy.r;

public class RemoveZeros {

    /**
     * 3726. 移除十进制表示中的所有零
     * 1 <= n <= 10^15
     */
    public long removeZeros(long n) {
        long res = 0;
        long carry = 1;
        while (n > 0) {
            long remain = n % 10;
            if (remain != 0) {
               res += remain * carry;
               carry *= 10;
            }
            n /= 10;
        }
        return res;
    }

}
