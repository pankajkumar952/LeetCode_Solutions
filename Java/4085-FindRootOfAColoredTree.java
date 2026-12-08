
import java.util.*;

class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        int n = colors.length();

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        int[] indegree = new int[n];

        for (int u = 0; u < n; u++) {
            for (int v : graph[u]) {
                if (nextColor(colors.charAt(u)) == colors.charAt(v)) {
                    indegree[v]++;
                } else if (nextColor(colors.charAt(v)) != colors.charAt(u)) {
                    return -1;
                }
            }
        }

        int root = -1;

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                if (root != -1) {
                    return -1;
                }
                root = i;
            }

            if (indegree[i] > 1) {
                return -1;
            }
        }

        return root;
    }

    private char nextColor(char c) {
        if (c == 'R') return 'B';
        if (c == 'B') return 'W';
        return 'R';
    }
}
