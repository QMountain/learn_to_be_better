package algorithm.leetcode.easy.v;

public class ValidPalindrome {

    /**
     * LCR 019. 验证回文串 II
     * 1 <= s.length <= 105
     * s 由小写英文字母组成
     */
    public boolean validPalindrome(String s) {
        int length = s.length();
        if (length <= 2) return true;
        if (s.charAt(0) == s.charAt(length - 1)) {
            return validPalindrome(s.substring(1, length - 1));
        }
        boolean b = strictPalindrome(s.substring(0, length - 1));
        if (b) return true;
        return strictPalindrome(s.substring(1, length));
    }
    public boolean strictPalindrome(String s) {
        int length = s.length();
        if (length == 1) return true;
        if (length == 2) return s.charAt(0) == s.charAt(1);
        int half = length / 2;
        for (int i = 0; i < half; i++) {
            if (s.charAt(i) != s.charAt(length - i - 1)) return false;
        }
        return true;
    }

    public boolean validPalindrome2(String s) {
        int length = s.length();
        int diff = -1;
        for (int i = 0; i < length / 2; i++) {
            if (s.charAt(i) != s.charAt(length-1-i)) {
                diff = i;
                break;
            }
        }
        if (diff == -1) {
            return true;
        }
        boolean eq = true;
        for (int i = diff+1; i < (length+1)/2; i++) {
            if (s.charAt(i) != s.charAt(length-i)) {
                eq = false;
                break;
            }
        }
        if (eq) {
            return true;
        }
        for (int i = diff; i < (length-1)/2; i++) {
            if (s.charAt(i) != s.charAt(length-2-i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome validPalindrome = new ValidPalindrome();
        System.out.println(validPalindrome.validPalindrome("eedede"));
        System.out.println(!validPalindrome.validPalindrome("abc"));
        System.out.println(validPalindrome.validPalindrome("abca"));
        System.out.println(validPalindrome.validPalindrome("aba"));
    }
}
