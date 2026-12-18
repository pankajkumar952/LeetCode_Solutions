

class Solution {
    public long minimumCost(int[] nums, int[] cost, long k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long totalCost = prefixCost[n];

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE / 2);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long current = dp[j]
                        + prefixNums[i] * (prefixCost[i] - prefixCost[j]);

                if (i < n) {
                    current += k * (totalCost - prefixCost[i]);
                }

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n] + k * totalCost;
    }
}
