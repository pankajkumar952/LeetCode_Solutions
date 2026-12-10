
import java.util.*;

class Solution {
    public int maxCandies(int[] status, int[] candies, int[][] keys,
                          int[][] containedBoxes, int[] initialBoxes) {

        int n = status.length;
        boolean[] hasBox = new boolean[n];
        boolean[] hasKey = new boolean[n];
        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();

        for (int box : initialBoxes) {
            hasBox[box] = true;
        }

        for (int i = 0; i < n; i++) {
            if (status[i] == 1) {
                hasKey[i] = true;
            }
        }

        for (int box : initialBoxes) {
            if (hasKey[box]) {
                queue.offer(box);
                visited[box] = true;
            }
        }

        int total = 0;

        while (!queue.isEmpty()) {
            int box = queue.poll();

            total += candies[box];

            for (int key : keys[box]) {
                hasKey[key] = true;

                if (hasBox[key] && !visited[key]) {
                    queue.offer(key);
                    visited[key] = true;
                }
            }

            for (int newBox : containedBoxes[box]) {
                hasBox[newBox] = true;

                if (hasKey[newBox] && !visited[newBox]) {
                    queue.offer(newBox);
                    visited[newBox] = true;
                }
            }
        }

        return total;
    }
}
