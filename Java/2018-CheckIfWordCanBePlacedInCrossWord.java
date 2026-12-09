

class Solution {
    public boolean placeWordInCrossword(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        int len = word.length();

        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '#') continue;

                for (int[] d : dirs) {
                    int r = i - d[0];
                    int c = j - d[1];

                    if (r >= 0 && r < m && c >= 0 && c < n && board[r][c] != '#')
                        continue;

                    int k = 0;
                    int x = i;
                    int y = j;

                    while (k < len && x >= 0 && x < m && y >= 0 && y < n &&
                           board[x][y] != '#' &&
                           (board[x][y] == ' ' || board[x][y] == word.charAt(k))) {
                        k++;
                        x += d[0];
                        y += d[1];
                    }

                    if (k == len) {
                        if (x < 0 || x >= m || y < 0 || y >= n || board[x][y] == '#')
                            return true;
                    }
                }
            }
        }

        return false;
    }
}
