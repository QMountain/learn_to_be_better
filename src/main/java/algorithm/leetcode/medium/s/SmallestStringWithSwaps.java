package algorithm.leetcode.medium.s;

import java.util.*;

public class SmallestStringWithSwaps {

    /**
     * 1202. 交换字符串中的元素
     * 1 <= s.length <= 10^5
     * 0 <= pairs.length <= 10^5
     * 0 <= pairs[i][0], pairs[i][1] < s.length
     * s 中只含有小写英文字母
     */
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        Map<Integer, Set<Integer>> map = new HashMap<>();
        for (List<Integer> pair : pairs) {
            map.computeIfAbsent(pair.get(0), k -> new HashSet<>()).add(pair.get(1));
            map.computeIfAbsent(pair.get(1), k -> new HashSet<>()).add(pair.get(0));
        }
        int length = s.length();
        char[] charArray = s.toCharArray();
        boolean[] sorted = new boolean[length];
        for (int i = 0; i < length; i++) {
            if (!sorted[i]) {
                sort(i, map, sorted, charArray);
            }
        }
        return String.valueOf(charArray);
    }

    public void sort(int i, Map<Integer, Set<Integer>> map, boolean[] sorted, char[] charArray) {
        TreeSet<Integer> set = new TreeSet<>();
        Set<Integer> children = new HashSet<>();
        children.add(i);
        sorted[i] = true;
        while (!children.isEmpty()) {
            set.addAll(children);
            Set<Integer> nextChildren = new HashSet<>();
            for (Integer integer : children) {
                Set<Integer> next = map.get(integer);
                if (next != null) {
                    for (Integer i1 : next) {
                        if (!set.contains(i1)) {
                            nextChildren.add(i1);
                            sorted[i1] = true;
                        }
                    }
                }
            }
            children = nextChildren;
        }
        char[] sortedArray = new char[set.size()];
        int index = 0;
        for (Integer integer : set) {
            sortedArray[index++] = charArray[integer];
        }
        Arrays.sort(sortedArray);
        index = 0;
        while (!set.isEmpty()) {
            charArray[set.pollFirst()] = sortedArray[index++];
        }
    }

    public static void main(String[] args) {
        SmallestStringWithSwaps smallestStringWithSwaps = new SmallestStringWithSwaps();
        System.out.println("bdhhibtirjoxwyyyy".equals(smallestStringWithSwaps.smallestStringWithSwaps(
                "yhiihxbordwyjybyt",
                List.of(List.of(9, 1),
                        List.of(5, 11),
                        List.of(9, 7),
                        List.of(2, 7),
                        List.of(14, 16),
                        List.of(6, 16),
                        List.of(0, 5),
                        List.of(12, 9),
                        List.of(6, 5),
                        List.of(9, 10),
                        List.of(4, 7),
                        List.of(3, 2),
                        List.of(10, 1),
                        List.of(3, 15),
                        List.of(12, 4),
                        List.of(10, 10),
                        List.of(15, 12)))));
        System.out.println("abcd".equals(smallestStringWithSwaps.smallestStringWithSwaps("dcab",
                List.of(List.of(0, 3),
                        List.of(1, 2),
                        List.of(0, 2)))));
        System.out.println("bacd".equals(smallestStringWithSwaps.smallestStringWithSwaps("dcab",
                List.of(List.of(0, 3),
                        List.of(1, 2)))));
    }
}
