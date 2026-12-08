
class Solution {
    public int minDays(int n) {
        int[] dp = new int[n + 1];

        java.util.Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 0; i <= n; i++) {
            if (dp[i] == Integer.MAX_VALUE) {
                continue;
            }

            for (int k = 1; ; k++) {
                int points = k * (k + 1) / 2;

                if (i + points > n) {
                    break;
                }

                dp[i + points] = Math.min(
                    dp[i + points],
                    dp[i] + k + 1
                );
            }
        }

        return dp[n] - 1;
    }
}

