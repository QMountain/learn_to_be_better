package algorithm.leetcode.medium.f;

import java.util.*;

public class FindFarmland {

    /**
     * 1992. 找到所有的农场组
     * m == land.length
     * n == land[i].length
     * 1 <= m, n <= 300
     * land 只包含 0 和 1 。
     * 农场组都是 矩形 的形状。
     */
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (land[i][j] == 1) {
                    int mr = i;
                    int mc = j;
                    Set<int[]> set = new HashSet<>();
                    set.add(new int[]{i, j});
                    while (!set.isEmpty()) {
                        Set<int[]> next = new HashSet<>();
                        for (int[] p : set) {
                            if (p[0] > 0 && land[p[0] - 1][p[1]] == 1) {
                                next.add(new int[]{p[0] - 1, p[1]});
                                land[p[0] - 1][p[1]] = 0;
                            }
                            if (p[0] < rows - 1 && land[p[0] + 1][p[1]] == 1) {
                                next.add(new int[]{p[0] + 1, p[1]});
                                land[p[0] + 1][p[1]] = 0;
                                mr = Math.max(mr, p[0] + 1);
                            }
                            if (p[1] > 0 && land[p[0]][p[1] - 1] == 1) {
                                next.add(new int[]{p[0], p[1] - 1});
                                land[p[0]][p[1] - 1] = 0;
                            }
                            if (p[1] < cols - 1 && land[p[0]][p[1] + 1] == 1) {
                                next.add(new int[]{p[0], p[1] + 1});
                                land[p[0]][p[1] + 1] = 0;
                                mc = Math.max(mc, p[1] + 1);
                            }
                            land[p[0]][p[1]] = 0;
                        }
                        set = next;
                    }
                    list.add(new int[]{i, j, mr, mc});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }

    public static void main(String[] args) {
        FindFarmland f = new FindFarmland();
        System.out.println(Arrays.deepToString(f.findFarmland(
                new int[][]{{1,0,0},{0,1,1},{0,1,1}}
        )));
    }
}
