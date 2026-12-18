
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int ans = 2;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long diff = (long) nums[j] - nums[i];
                int len = j - i + 1;

                if (len == 2) {
                    ans = Math.max(ans, 2);
                }
            }
        }

        return ans;
    }
}
