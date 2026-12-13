package algorithm.leetcode.hard.c;

public class CountPyramids {

    /**
     * 2088. 统计农场中肥沃金字塔的数目
     * m == grid.length
     * n == grid[i].length
     * 1 <= m, n <= 1000
     * 1 <= m * n <= 10^5
     * grid[i][j] 要么是 0 ，要么是 1 。
     */
    public int countPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] prefixSum = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j == 0) {
                    prefixSum[i][j] = grid[i][j];
                } else {
                    prefixSum[i][j] = prefixSum[i][j - 1] + grid[i][j];
                }
            }
        }
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    int r = i + 1;
                    int c = j - 1;
                    int len = 3;
                    while (r < rows && c >= 0 && c + len - 1 < cols) {
                        if (grid[r][c] == 1 && prefixSum[r][c+len-1] - prefixSum[r][c] == len - 1) {
                            count++;
                            r++;
                            c--;
                            len += 2;
                        } else {
                            break;
                        }
                    }
                    r = i - 1;
                    c = j - 1;
                    len = 3;
                    while (r >= 0 && c >= 0 && c + len - 1 < cols) {
                        if (grid[r][c] == 1 && prefixSum[r][c+len-1] - prefixSum[r][c] == len - 1) {
                            count++;
                            r--;
                            c--;
                            len += 2;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        CountPyramids countPyramids = new CountPyramids();
        System.out.println(countPyramids.countPyramids(new int[][]{{0,1,1,0},{1,1,1,1}}));
    }
}
