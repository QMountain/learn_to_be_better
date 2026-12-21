package algorithm.leetcode.easy.m;

import java.util.Arrays;

public class MinDeletion {

    /**
     * 3545. 不同字符数量最多为 K 时的最少删除数
     * 1 <= s.length <= 16
     * 1 <= k <= 16
     * s 仅由小写英文字母组成。
     */
    public int minDeletion(String s, int k) {
        char[] charArray = s.toCharArray();
        int[] cnt = new int[26];
        for (char c : charArray) {
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += cnt[25 - i];
        }
        return s.length() - sum;
    }

}
