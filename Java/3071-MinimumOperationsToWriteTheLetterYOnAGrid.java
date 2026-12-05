

class Solution {
    public int minimumOperationsToWriteY(int[][] grid) {
        int n = grid.length;
        int mid = n / 2;

        int[] y = new int[3];
        int[] nonY = new int[3];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                boolean isY = false;

                if (i <= mid && (j == i || j == n - 1 - i)) {
                    isY = true;
                }

                if (i > mid && j == mid) {
                    isY = true;
                }

                if (isY) {
                    y[grid[i][j]]++;
                } else {
                    nonY[grid[i][j]]++;
                }
            }
        }

        int ans = Integer.MAX_VALUE;

        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                if (a != b) {
                    int operations = 0;

                    for (int k = 0; k < 3; k++) {
                        if (k != a) {
                            operations += y[k];
                        }

                        if (k != b) {
                            operations += nonY[k];
                        }
                    }

                    ans = Math.min(ans, operations);
                }
            }
        }

        return ans;
    }
}
