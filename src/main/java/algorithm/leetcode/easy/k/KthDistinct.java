package algorithm.leetcode.easy.k;

import java.util.HashMap;
import java.util.Map;

public class KthDistinct {

    /**
     * 2053. 数组中第 K 个独一无二的字符串
     * 1 <= k <= arr.length <= 1000
     * 1 <= arr[i].length <= 5
     * arr[i] 只包含小写英文字母。
     */
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        int count = 0;
        for (String s : arr) {
            Integer val = map.get(s);
            if (val == 1) {
                if (++count == k) {
                    return s;
                }
            }
        }
        return "";
    }

}
