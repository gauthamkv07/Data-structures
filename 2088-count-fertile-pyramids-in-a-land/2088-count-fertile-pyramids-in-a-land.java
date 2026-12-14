class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length, res = 0;
        int[][] f = new int[m][n];

        for(int i = m - 1; i >= 0; i--) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 0) {
                    f[i][j] = -1;
                    continue;
                }

                if(j == 0 || j == n-1 || i == m-1) {
                    f[i][j] = 0;
                    continue;
                }

                int a = f[i+1][j-1], b = f[i+1][j], c = f[i+1][j+1];
                f[i][j] = Math.min(a, Math.min(b,c)) + 1;

                res += f[i][j];
            }
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 0) {
                    f[i][j] = -1;
                    continue;
                }

                if(j == 0 || j == n-1 || i == 0) {
                    f[i][j] = 0;
                    continue;
                }

                int a = f[i-1][j-1], b = f[i-1][j], c = f[i-1][j+1];
                f[i][j] = Math.min(a, Math.min(b,c)) + 1;

                res += f[i][j];
            }
        }

        return res;
    }
}