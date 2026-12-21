package algorithm.leetcode.easy.c;

import java.util.HashMap;
import java.util.Map;

public class CountWords {

    /**
     * 2085. 统计出现过一次的公共字符串
     * 1 <= words1.length, words2.length <= 1000
     * 1 <= words1[i].length, words2[j].length <= 30
     * words1[i] 和 words2[j] 都只包含小写英文字母。
     */
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> map1 = new HashMap<>();
        for (String s : words1) {
            map1.put(s, map1.getOrDefault(s, 0) + 1);
        }
        Map<String, Integer> map2 = new HashMap<>();
        for (String s : words2) {
            map2.put(s, map2.getOrDefault(s, 0) + 1);
        }
        int res = 0;
        for (Map.Entry<String, Integer> entry : map1.entrySet()) {
            Integer value = entry.getValue();
            if (value == 1) {
                if (map2.getOrDefault(entry.getKey(), 0) == 1) {
                    res++;
                }
            }
        }
        return res;
    }

}
