package algorithm.leetcode.medium.m;

public class MinimumBuckets {

    /**
     * 2086. 喂食仓鼠的最小食物桶数
     * 1 <= hamsters.length <= 10^5
     * hamsters[i] 要么是 'H' ，要么是 '.' 。
     */
    public int minimumBuckets(String hamsters) {
        if (hamsters.endsWith("HH")) {
            return -1;
        }
        int ans = 0;
        int prevHamsterIndex = -1;
        // 0 饿着没吃 1单独吃左边的 2单独吃右边的 3吃左边公共的
        int prevHamsterStaus = 3;
        int length = hamsters.length();
        for (int i = 0; i < length; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 和左边的挨着
                if (i - prevHamsterIndex == 1) {
                    if (prevHamsterStaus == 0) {
                        return -1;
                    }
                    prevHamsterStaus = 0;
                } else if (i - prevHamsterIndex == 2) {
                    // 能和左边的一起吃
                    if (prevHamsterStaus == 2) {
                        prevHamsterStaus = 3;
                    } else {
                        // 不能和左边的一起吃，那就只能自己吃左边的
                        prevHamsterStaus = 1;
                        ans++;
                    }
                } else {
                    prevHamsterStaus = 1;
                    ans++;
                }
                prevHamsterIndex = i;
            } else {
                if (i - prevHamsterIndex == 1) {
                    if (prevHamsterStaus == 0) {
                        prevHamsterStaus = 2;
                        ans++;
                    } else if (prevHamsterStaus == 1) {
                        prevHamsterStaus = 2;
                    }
                }
            }
        }
        if (prevHamsterStaus == 0) {
            return -1;
        }
        return ans;
    }

    public static void main(String[] args) {
        MinimumBuckets minimumBuckets = new MinimumBuckets();
        System.out.println(2 == minimumBuckets.minimumBuckets("H..H"));
        System.out.println(1 == minimumBuckets.minimumBuckets(".H.H."));
        System.out.println(-1 == minimumBuckets.minimumBuckets(".HHH."));
    }
}
