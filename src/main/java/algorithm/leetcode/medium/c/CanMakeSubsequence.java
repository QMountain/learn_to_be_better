package algorithm.leetcode.medium.c;

public class CanMakeSubsequence {

    public boolean canMakeSubsequence(String s, String t) {
        int sl = s.length();
        if (sl == 1) {
            return true;
        }
        int tl = t.length();
        boolean b = s.charAt(0) == t.charAt(0);
        int usedCanTryIndex = 1;
        int unUsedCanTryIndex = b ? 1 : 0;
        for (int i = 1; i < tl; i++) {
            char tc = t.charAt(i);
            char sUsed = s.charAt(usedCanTryIndex);
            if (sUsed == tc) {
                usedCanTryIndex++;
            } else {
                usedCanTryIndex = Math.max(usedCanTryIndex, unUsedCanTryIndex + 1);
            }
            if (usedCanTryIndex == sl) {
                return true;
            }
            char sUnused = s.charAt(unUsedCanTryIndex);
            if (sUnused == tc) {
                unUsedCanTryIndex++;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        CanMakeSubsequence cs = new CanMakeSubsequence();
        System.out.println(cs.canMakeSubsequence("ikl", "hkgi"));
        System.out.println(cs.canMakeSubsequence("zya", "yzbbyz"));
        System.out.println(cs.canMakeSubsequence("cat", "chat"));
    }
}
