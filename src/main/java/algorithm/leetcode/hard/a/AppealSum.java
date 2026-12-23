package algorithm.leetcode.hard.a;

import java.util.*;

public class AppealSum {

    /**
     * 2262. 字符串的总引力
     * 1 <= s.length <= 10^5
     * s 由小写英文字母组成
     */
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long)(i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }

    /**
     * 2262. 字符串的总引力
     * 1 <= s.length <= 10^5
     * s 由小写英文字母组成
     * 63/77 超时
     */
    public long appealSum6377Timeout(String s) {
        int length = s.length();
        int ans = 0;
        for (int i = 0; i < length; i++) {
            int flag = 0;
            for (int j = i; j < length; j++) {
                flag |= 1 << (s.charAt(j) - 'a');
                ans += Integer.bitCount(flag);
            }
        }
        return ans;
    }

    /**
     * 2262. 字符串的总引力
     * 1 <= s.length <= 10^5
     * s 由小写英文字母组成
     * 63/77 超时
     */
    public long appealSum6377(String s) {
        int length = s.length();
        int ans = 0;
        for (int i = 0; i < length; i++) {
            Map<Character, Integer> map = new HashMap<>();
            for (int j = i; j < length; j++) {
                map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) + 1);
                ans += map.size();
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        AppealSum appealSum = new AppealSum();
        // 1 1 2 2
        // 1 2 2
        // 1 1
        // 1
        System.out.println(14 == appealSum.appealSum("rrff"));
        System.out.println(20 == appealSum.appealSum("code"));
        System.out.println(28 == appealSum.appealSum("abbca"));
    }
}
