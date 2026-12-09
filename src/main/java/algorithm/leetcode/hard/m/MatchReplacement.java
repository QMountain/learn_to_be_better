package algorithm.leetcode.hard.m;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MatchReplacement {

    /**
     * 2301. 替换字符后匹配
     * 1 <= sub.length <= s.length <= 5000
     * 0 <= mappings.length <= 1000
     * mappings[i].length == 2
     * oldi != newi
     * s 和 sub 只包含大写和小写英文字母和数字。
     * oldi 和 newi 是大写、小写字母或者是个数字。
     */
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] mapping : mappings) {
            map.computeIfAbsent(mapping[0], i -> new HashSet<>()).add(mapping[1]);
        }
        int sl = s.length();
        int subLen = sub.length();
        for (int i = 0; i <= sl - subLen; i++) {
            boolean match = true;
            for (int j = 0; j < subLen; j++) {
                char c1 = s.charAt(i + j);
                char c2 = sub.charAt(j);
                if (c1 != c2) {
                    Set<Character> characters = map.get(c2);
                    if (characters == null) {
                        match = false;
                        break;
                    }
                    if (!characters.contains(c1)) {
                        match = false;
                        break;
                    }
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        MatchReplacement mr = new MatchReplacement();
        System.out.println(mr.matchReplacement(
                "fool3e7bar", "leet", new char[][]{
                        {'e', '3'},
                        {'t', '7'},
                        {'t', '8'}}));
        System.out.println(mr.matchReplacement(
                "fooleetbar", "f00l", new char[][]{
                        {'o', '0'}}));
        System.out.println(mr.matchReplacement(
                "Fool33tbaR", "leetd", new char[][]{
                        {'e', '3'},
                        {'t', '7'},
                        {'t', '8'},
                        {'d', 'b'},
                        {'p', 'b'}}));
        System.out.println(mr.matchReplacement(
                "llllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrllllllllllllllllllllllllllllllllrlllllllllllllllllllllllllllllllll",
                "lllllllllllllllllllllllllllllllll",
                new char[][]{{'l','a'},{'l','b'},{'l','c'},{'l','d'},{'l','e'},{'l','f'},{'l','g'},{'l','h'},{'l','i'},{'l','j'},{'l','k'},{'l','m'},{'l','n'},{'l','o'},{'l','p'},{'l','q'},{'l','s'},{'l','t'},{'l','u'},{'l','v'},{'l','w'},{'l','x'},{'l','y'},{'l','z'},{'l','0'},{'l','1'},{'l','2'},{'l','3'},{'l','4'},{'l','5'},{'l','6'},{'l','7'},{'l','8'},{'l','9'},{'r','a'},{'r','b'},{'r','c'},{'r','d'},{'r','e'},{'r','f'},{'r','g'},{'r','h'},{'r','i'},{'r','j'},{'r','k'},{'r','m'},{'r','n'},{'r','o'},{'r','p'},{'r','q'},{'r','s'},{'r','t'},{'r','u'},{'r','v'},{'r','w'},{'r','x'},{'r','y'},{'r','z'},{'r','0'},{'r','1'},{'r','2'},{'r','3'},{'r','4'},{'r','5'},{'r','6'},{'r','7'},{'r','8'},{'r','9'}}
        ));
    }
}
