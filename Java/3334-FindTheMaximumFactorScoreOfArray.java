
class Solution {
    public long maxScore(int[] nums) {
        int n = nums.length;
        long ans = 0;

        for (int skip = -1; skip < n; skip++) {
            long gcd = 0;
            long lcm = 1;
            int count = 0;

            for (int i = 0; i < n; i++) {
                if (i == skip) {
                    continue;
                }

                long x = nums[i];

                gcd = gcd(gcd, x);
                lcm = (lcm / gcd(lcm, x)) * x;
                count++;
            }

            long score = count == 0 ? 0 : gcd * lcm;
            ans = Math.max(ans, score);
        }

        return ans;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
