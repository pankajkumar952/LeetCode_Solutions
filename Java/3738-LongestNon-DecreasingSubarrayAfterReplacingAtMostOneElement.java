

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;
            if (i > 0 && nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;
            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            if (l > 0 && r > 0) {
                if (nums[i - 1] <= nums[i + 1]) {
                    ans = Math.max(ans, l + r + 1);
                }
            }

            ans = Math.max(ans, l + 1);
            ans = Math.max(ans, r + 1);
        }

        return Math.min(ans, n);
    }
}
