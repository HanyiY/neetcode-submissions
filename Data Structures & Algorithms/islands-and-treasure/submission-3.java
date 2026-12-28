class Solution {
    //multi-source BFS init from 0
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        int m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0)    q.offer(new int[]{i, j});
            }
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int[] dir: DIRS) {
                int newRow = cur[0] + dir[0];
                int newCol = cur[1] + dir[1];
                if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && grid[newRow][newCol] == 2147483647) {
                    grid[newRow][newCol] = grid[cur[0]][cur[1]] + 1;
                    q.offer(new int[]{newRow, newCol});
                }
            }
        }
        // O(mn), O(mn)
    }
}
