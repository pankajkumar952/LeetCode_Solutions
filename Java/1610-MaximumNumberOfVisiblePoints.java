import java.util.*;

class Solution {
    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
        List<Double> angles = new ArrayList<>();
        int same = 0;

        int x = location.get(0);
        int y = location.get(1);

        for (List<Integer> p : points) {
            int dx = p.get(0) - x;
            int dy = p.get(1) - y;

            if (dx == 0 && dy == 0) {
                same++;
            } else {
                double a = Math.atan2(dy, dx) * 180.0 / Math.PI;
                angles.add(a);
            }
        }

        Collections.sort(angles);

        int n = angles.size();

        for (int i = 0; i < n; i++) {
            angles.add(angles.get(i) + 360.0);
        }

        int max = 0;
        int right = 0;

        for (int left = 0; left < n; left++) {
            while (right < 2 * n && angles.get(right) - angles.get(left) <= angle + 1e-9) {
                right++;
            }

            max = Math.max(max, right - left);
        }

        return max + same;
    }
}
