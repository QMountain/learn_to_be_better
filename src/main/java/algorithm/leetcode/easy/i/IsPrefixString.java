package algorithm.leetcode.easy.i;

public class IsPrefixString {

    /**
     * 1961. 检查字符串是否为数组前缀
     * 1 <= words.length <= 100
     * 1 <= words[i].length <= 20
     * 1 <= s.length <= 1000
     * words[i] 和 s 仅由小写英文字母组成
     */
    public boolean isPrefixString(String s, String[] words) {
        int length = s.length();
        int si = 0;
        for (String word : words) {
            if (word.length() > length - si) {
                return false;
            }
            char[] charArray = word.toCharArray();
            for (char c : charArray) {
                if (c == s.charAt(si)) {
                    if (++si == length) {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }
        return false;
    }

}
