package algorithm.leetcode.easy.c;

import java.util.HashMap;
import java.util.Map;

public class CountVowelSubstrings {

    /**
     * 2062. 统计字符串中的元音子字符串
     * 1 <= word.length <= 100
     * word 仅由小写英文字母组成
     */
    public int countVowelSubstrings(String word) {
        int length = word.length();
        int ans = 0;
        // a e i o u         1 2 4 8 16
        for (int i = 0; i < length - 4; i++) {
            int curr = 0;
            for (int j = i; j < length; j++) {
                char c = word.charAt(j);
                if (c == 'a') {
                    curr |= 16;
                } else if (c == 'e') {
                    curr |= 8;
                } else if (c == 'i') {
                    curr |= 4;
                } else if (c == 'o') {
                    curr |= 2;
                } else if (c == 'u') {
                    curr |= 1;
                } else {
                    break;
                }
                if (curr == 31) {
                    ans++;
                }
            }
        }
        return ans;
    }

    /**
     * 1 <= word.length <= 100
     * word 仅由小写英文字母组成
     */
    public int countVowelSubstrings2(String word) {
        int length = word.length();
        if (length < 5) {
            return 0;
        }
        Map<Character, Integer> positionMap = new HashMap<>();
        positionMap.put('a', 0);
        positionMap.put('e', 1);
        positionMap.put('i', 2);
        positionMap.put('o', 3);
        positionMap.put('u', 4);
        int[] count = new int[5];
        int ans = 0;
        int flag = 0;
        int start = -1;
        for (int i = 0; i < length; i++) {
            char c = word.charAt(i);
            Integer position = positionMap.getOrDefault(c, -1);
            if (position == -1) {
                start = -1;
                continue;
            }
            if (start == -1) {
                start = i;
                count = new int[5];
                count[position]++;
                flag = 1 << position;
            } else {
                count[position]++;
                flag |= 1 << position;
                if (flag == 31) {
                    int x = i;
                    while (x < length && positionMap.containsKey(word.charAt(x))) {
                        ans++;
                        x++;
                    }
                    Integer k = positionMap.get(word.charAt(start));
                    if (count[k]-- == 1) {
                        flag -= 1 << k;
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        CountVowelSubstrings countVowelSubstrings = new CountVowelSubstrings();
        System.out.println(7 == countVowelSubstrings.countVowelSubstrings(
                "cuaieuouac"));
        System.out.println(2 == countVowelSubstrings.countVowelSubstrings(
                "aeiouu"));
    }
}
