class Solution {
     public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int time = 0, fresh = 0;

        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

      
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        while (!q.isEmpty() && fresh > 0) {

            int size = q.size();

            for (int s = 0; s < size; s++) {

                int[] curr = q.poll();

                int x = curr[0];
                int y = curr[1];

                for (int k = 0; k < 4; k++) {

                    int nx = x + dx[k];
                    int ny = y + dy[k];

                    if (nx >= 0 && ny >= 0 &&
                        nx < m && ny < n &&
                        grid[nx][ny] == 1) {

                        grid[nx][ny] = 2;
                        fresh--;

                        q.add(new int[]{nx, ny});
                    }
                }
            }

            time++;
        }

        return fresh == 0 ? time : -1;
        }
     }
