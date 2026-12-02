/*
    778. Swim in Rising Water
    Hard
    You are given an n x n integer matrix grid where each value grid[i][j] represents the elevation at that point (i, j).

    It starts raining, and water gradually rises over time. At time t, the water level is t, meaning any cell with elevation less than equal to t is submerged or reachable.

    You can swim from a square to another 4-directionally adjacent square if and only if the elevation of both squares individually are at most t. You can swim infinite distances in zero time. Of course, you must stay within the boundaries of the grid during your swim.

    Return the minimum time until you can reach the bottom right square (n - 1, n - 1) if you start at the top left square (0, 0).
*/
// Using Dijkstra's algorithm : O(n^2 logn)tc & O(n^2)sc
class Solution {
    public int swimInWater(int[][] grid) {
        int N = grid.length;
        boolean[][] visit = new boolean[N][N];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};

        minHeap.offer(new int[]{grid[0][0],0,0});
        visit[0][0]= true;

        while(!minHeap.isEmpty()){
            int[] cur = minHeap.poll();
            int t = cur[0], r = cur[1], c= cur[2];
            if(r==N-1 && c==N-1){
                return t;
            }

            for(int[] dir : directions){
                int neiR = r+dir[0], neiC = c+dir[1];
                if(neiR>=0 && neiC >=0 && neiR<N && neiC<N && !visit[neiR][neiC]){
                    visit[neiR][neiC] = true;
                    minHeap.offer(new int[]{Math.max(t, grid[neiR][neiC]),neiR,neiC});
                }
            }
        }
        return N*N;
    }
}

// Using Binary Search + DFS : O(n^2 logn)tc & O(n^2)sc
public class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visit = new boolean[n][n];
        int minH = grid[0][0], maxH = grid[0][0];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                maxH = Math.max(maxH, grid[row][col]);
                minH = Math.min(minH, grid[row][col]);
            }
        }

        int l = minH, r = maxH;
        while (l < r) {
            int m = (l + r) >> 1;
            if (dfs(grid, visit, 0, 0, m)) {
                r = m;
            } else {
                l = m + 1;
            }
            for (int row = 0; row < n; row++) {
                Arrays.fill(visit[row], false);
            }
        }
        return r;
    }

    private boolean dfs(int[][] grid, boolean[][] visit, int r, int c, int t) {
        if (r < 0 || c < 0 || r >= grid.length ||
            c >= grid.length || visit[r][c] || grid[r][c] > t) {
            return false;
        }
        if (r == grid.length - 1 && c == grid.length - 1) {
            return true;
        }
        visit[r][c] = true;
        return dfs(grid, visit, r + 1, c, t) ||
               dfs(grid, visit, r - 1, c, t) ||
               dfs(grid, visit, r, c + 1, t) ||
               dfs(grid, visit, r, c - 1, t);
    }
}