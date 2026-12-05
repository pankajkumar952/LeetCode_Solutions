class Solution {
    public long maxRunTime(int n, int[] batteries) {
        long total = 0;

        for (int battery : batteries) {
            total += battery;
        }

        long left = 0;
        long right = total / n;

        while (left < right) {
            long mid = left + (right - left + 1) / 2;

            long available = 0;

            for (int battery : batteries) {
                available += Math.min(battery, mid);
            }

            if (available >= mid * n) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }
}
