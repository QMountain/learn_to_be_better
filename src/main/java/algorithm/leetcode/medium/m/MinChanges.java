package algorithm.leetcode.medium.m;

public class MinChanges {

    /**
     * 2914. 使二进制字符串变美丽的最少修改次数
     */
    public int minChanges(String s) {
        int ans = 0;
        char[] charArray = s.toCharArray();
        int length = charArray.length;
        for (int i = 0; i < length; i+=2) {
            if (charArray[i] != charArray[i+1]) {
                ans++;
            }
        }
        return ans;
    }

}
