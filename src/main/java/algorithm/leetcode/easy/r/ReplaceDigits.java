package algorithm.leetcode.easy.r;

public class ReplaceDigits {

    /**
     * 1844. 将所有数字用字符替换
     * 1 <= s.length <= 100
     * s 只包含小写英文字母和数字。
     * 对所有 奇数 下标处的 i ，满足 shift(s[i-1], s[i]) <= 'z' 。
     */
    public String replaceDigits(String s) {
        char[] charArray = s.toCharArray();
        int length = charArray.length;
        for (int i = 1; i < length; i+=2) {
            charArray[i] = (char) (charArray[i-1] + (charArray[i] - '0'));
        }
        return String.valueOf(charArray);
    }

}
