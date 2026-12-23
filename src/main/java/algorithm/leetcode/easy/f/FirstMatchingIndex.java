package algorithm.leetcode.easy.f;

public class FirstMatchingIndex {

    /**
     * 3884. 双端字符匹配
     */
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] charArray = s.toCharArray();
        while (left <= right) {
            if (charArray[left] == charArray[right]) {
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
}
