
import java.util.*;

class Solution {
    public int minCost(int n, int[][] edges) {
        List<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            int w = e[2];

            graph[u].add(new int[]{v, w});
            graph[v].add(new int[]{u, 2 * w});
        }

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        pq.offer(new long[]{0, 0});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            int u = (int) curr[0];
            long cost = curr[1];

            if (cost != dist[u]) {
                continue;
            }

            if (u == n - 1) {
                return (int) cost;
            }

            for (int[] next : graph[u]) {
                int v = next[0];
                long newCost = cost + next[1];

                if (newCost < dist[v]) {
                    dist[v] = newCost;
                    pq.offer(new long[]{v, newCost});
                }
            }
        }

        return -1;
    }
}
