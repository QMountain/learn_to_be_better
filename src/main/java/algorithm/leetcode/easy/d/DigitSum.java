package algorithm.leetcode.easy.d;

public class DigitSum {

    /**
     * 2243. 计算字符串的数字和
     * 1 <= s.length <= 100
     * 2 <= k <= 100
     * s 仅由数字（0 - 9）组成。
     */
    public String digitSum(String s, int k) {
        int length = s.length();
        if (length <= k) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        char[] charArray = s.toCharArray();
        for (int i = 0; i < length; i+=k) {
            int sum = 0;
            for (int j = i; j < i+k && j < length; j++) {
                sum += (charArray[j] - '0');
            }
            sb.append(sum);
        }
        return digitSum(sb.toString(), k);
    }

}
