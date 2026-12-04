
class Solution {

    int numEnclaves(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        // Add boundary land cells
        for (int i = 0; i < m; i++) {

            if (grid[i][0] == 1) {
                q.add(new int[]{i, 0});
                grid[i][0] = 0;
            }

            if (grid[i][n - 1] == 1) {
                q.add(new int[]{i, n - 1});
                grid[i][n - 1] = 0;
            }
        }

        for (int j = 0; j < n; j++) {

            if (grid[0][j] == 1) {
                q.add(new int[]{0, j});
                grid[0][j] = 0;
            }

            if (grid[m - 1][j] == 1) {
                q.add(new int[]{m - 1, j});
                grid[m - 1][j] = 0;
            }
        }

        // BFS
        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int i = curr[0];
            int j = curr[1];

            for (int k = 0; k < 4; k++) {

                int ni = i + dx[k];
                int nj = j + dy[k];

                if (ni >= 0 && nj >= 0 && ni < m && nj < n &&
                    grid[ni][nj] == 1) {

                    grid[ni][nj] = 0;
                    q.add(new int[]{ni, nj});
                }
            }
        }

        // Count remaining land cells
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}
