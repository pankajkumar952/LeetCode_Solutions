
import java.util.*;

class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;

        int[][] friends = new int[n][3];

        for (int i = 0; i < n; i++) {
            friends[i][0] = times[i][0];
            friends[i][1] = times[i][1];
            friends[i][2] = i;
        }

        Arrays.sort(friends, (a, b) -> a[0] - b[0]);

        PriorityQueue<int[]> occupied = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        PriorityQueue<Integer> available = new PriorityQueue<>();

        int nextChair = 0;

        for (int[] friend : friends) {
            int arrival = friend[0];
            int leaving = friend[1];
            int index = friend[2];

            while (!occupied.isEmpty() && occupied.peek()[0] <= arrival) {
                available.offer(occupied.poll()[1]);
            }

            int chair;

            if (!available.isEmpty()) {
                chair = available.poll();
            } else {
                chair = nextChair++;
            }

            if (index == targetFriend) {
                return chair;
            }

            occupied.offer(new int[]{leaving, chair});
        }

        return -1;
    }
}

