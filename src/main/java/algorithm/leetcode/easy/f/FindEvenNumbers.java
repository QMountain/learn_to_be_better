package algorithm.leetcode.easy.f;

import java.util.ArrayList;
import java.util.List;

public class FindEvenNumbers {

    /**
     * 2094. 找出 3 位偶数
     * 3 <= digits.length <= 100
     * 0 <= digits[i] <= 9
     */
    public int[] findEvenNumbers(int[] digits) {
        int[] cnt = new int[10];
        for (int digit : digits) {
            cnt[digit]++;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 100; i < 999; i += 2) {
            int one = i / 100;
            int two = i % 100 / 10;
            int three = i % 10;
            if (one == two && one == three) {
                if (cnt[one] >= 3) {
                    list.add(i);
                }
            } else if (one == three) {
                if (cnt[one] >= 2 && cnt[two] >= 1) {
                    list.add(i);
                }
            } else if (two == three) {
                if (cnt[two] >= 2 && cnt[one] >= 1) {
                    list.add(i);
                }
            } else if (one == two) {
                if (cnt[one] >= 2 && cnt[three] >= 1) {
                    list.add(i);
                }
            } else {
                if (cnt[one] >= 1 && cnt[two] >= 1 && cnt[three] >= 1) {
                    list.add(i);
                }
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

}
