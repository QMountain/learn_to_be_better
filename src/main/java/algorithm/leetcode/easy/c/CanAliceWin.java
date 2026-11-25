package algorithm.leetcode.easy.c;

public class CanAliceWin {

    /**
     * 3360. 移除石头游戏
     */
    public boolean canAliceWin(int n) {
        int cut = 0;
        for (int i = 10; i > 0; i--) {
            if (n >= i) {
                cut++;
                n -= i;
            } else {
                break;
            }
        }
        return cut % 2 == 1;
    }

}
