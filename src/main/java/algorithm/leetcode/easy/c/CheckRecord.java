package algorithm.leetcode.easy.c;

import java.math.BigDecimal;

public class CheckRecord {

    public boolean checkRecord(String s) {
        int countA = 0;
        int countContinuousL = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'A') {
                countContinuousL = 0;
                if (++countA >= 2) {
                    return false;
                }
            } else if (c == 'L') {
                if (++countContinuousL >= 3) {
                    return false;
                }
            } else {
                countContinuousL = 0;
            }
        }
        return true;
    }

    public boolean checkRecord2(String s) {
        if (s.contains("LLL")) {
            return false;
        }
        if (!s.contains("A")) {
            return true;
        }
        s = s.replaceFirst("A","");
        return !s.contains("A");
    }

    public static void main(String[] args) {
        CheckRecord checkRecord = new CheckRecord();
        //System.out.println(checkRecord.checkRecord("LALL"));
        long l = Math.abs((long) Integer.MIN_VALUE) % 60;
        System.out.println(l);
        System.out.println(Math.abs((long) Integer.MIN_VALUE));
        int i = Math.abs(Integer.MIN_VALUE) % 60;
        System.out.println(i);
        System.out.println(Math.abs(Integer.MIN_VALUE));
        final BigDecimal decimal = BigDecimal.valueOf(0.1F);
        System.out.println(decimal);
        final BigDecimal decimal2 = BigDecimal.valueOf(0.1D);
        System.out.println(decimal2);
        final BigDecimal decimal3 = BigDecimal.valueOf(0.1);
        System.out.println(decimal3);
        final BigDecimal decimal4 = BigDecimal.valueOf(0.3);
        System.out.println(decimal4);
    }
}
