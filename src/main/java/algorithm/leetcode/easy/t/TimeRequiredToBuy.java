package algorithm.leetcode.easy.t;

public class TimeRequiredToBuy {

    /**
     * 2073. 买票需要的时间
     * n == tickets.length
     * 1 <= n <= 100
     * 1 <= tickets[i] <= 100
     * 0 <= k < n
     */
    public int timeRequiredToBuy(int[] tickets, int k) {
        int needBuy = tickets[k];
        int entireWheelTimes = needBuy - 1;
        int ans = 0;
        int length = tickets.length;
        int lastWheelTimeTake = 0;
        for (int i = 0; i <= k; i++) {
            if (tickets[i] >= needBuy) {
                lastWheelTimeTake++;
            }
            ans += Math.min(tickets[i], entireWheelTimes);
        }
        for (int i = k + 1; i < length; i++) {
            ans += Math.min(tickets[i], entireWheelTimes);
        }
        return ans + lastWheelTimeTake;
    }

    public static void main(String[] args) {
        TimeRequiredToBuy timeRequiredToBuy = new TimeRequiredToBuy();
        System.out.println(8 == timeRequiredToBuy.timeRequiredToBuy(
                new int[]{5,1,1,1}, 0));
        System.out.println(6 == timeRequiredToBuy.timeRequiredToBuy(
                new int[]{2,3,2}, 2));
    }
}
