class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) {
            return 0;
        }

        int total = 0;

        // 1. Downward pyramids: apex at (r, c), expanding downward (r + 1)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1 || c == 0 || c == n - 1) {
                        dp[r][c] = 1;
                    } else {
                        int minChild = Math.min(
                            dp[r + 1][c - 1],
                            Math.min(dp[r + 1][c], dp[r + 1][c + 1])
                        );
                        dp[r][c] = 1 + minChild;
                    }
                    if (dp[r][c] > 1) {
                        total += dp[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids: apex at (r, c), expanding upward (r - 1)
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0 || c == 0 || c == n - 1) {
                        inv[r][c] = 1;
                    } else {
                        int minChild = Math.min(
                            inv[r - 1][c - 1],
                            Math.min(inv[r - 1][c], inv[r - 1][c + 1])
                        );
                        inv[r][c] = 1 + minChild;
                    }
                    if (inv[r][c] > 1) {
                        total += inv[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}