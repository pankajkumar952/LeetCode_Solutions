
class Solution {
    public int catMouseGame(int[][] graph) {
        int n = graph.length;

        int[][][] color = new int[n][n][3];
        int[][][] degree = new int[n][n][3];

        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                degree[m][c][1] = graph[m].length;

                for (int v : graph[c]) {
                    if (v != 0) {
                        degree[m][c][2]++;
                    }
                }
            }
        }

        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int turn = 1; turn <= 2; turn++) {
                color[0][i][turn] = 1;
                queue.offer(new int[]{0, i, turn, 1});

                if (i != 0) {
                    color[i][i][turn] = 2;
                    queue.offer(new int[]{i, i, turn, 2});
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] state = queue.poll();

            int m = state[0];
            int c = state[1];
            int turn = state[2];
            int result = state[3];

            if (m == 1 && c == 2 && turn == 1) {
                return result;
            }

            int prevTurn = 3 - turn;

            if (prevTurn == 1) {
                for (int pm : graph[m]) {
                    if (color[pm][c][prevTurn] != 0) {
                        continue;
                    }

                    if (result == 1) {
                        color[pm][c][prevTurn] = 1;
                        queue.offer(new int[]{pm, c, prevTurn, 1});
                    } else {
                        degree[pm][c][prevTurn]--;

                        if (degree[pm][c][prevTurn] == 0) {
                            color[pm][c][prevTurn] = 2;
                            queue.offer(new int[]{pm, c, prevTurn, 2});
                        }
                    }
                }
            } else {
                for (int pc : graph[c]) {
                    if (pc == 0 || color[m][pc][prevTurn] != 0) {
                        continue;
                    }

                    if (result == 2) {
                        color[m][pc][prevTurn] = 2;
                        queue.offer(new int[]{m, pc, prevTurn, 2});
                    } else {
                        degree[m][pc][prevTurn]--;

                        if (degree[m][pc][prevTurn] == 0) {
                            color[m][pc][prevTurn] = 1;
                            queue.offer(new int[]{m, pc, prevTurn, 1});
                        }
                    }
                }
            }
        }

        return color[1][2][1];
    }
}

