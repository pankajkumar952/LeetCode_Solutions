

class Solution {
    public int longestArithSeqLength(int[] nums) {
        int n = nums.length;
        int ans = 2;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 2;
        right[n - 1] = 2;

        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int len = 3;

                    int l = i - 2;
                    while (l >= 0 && nums[l + 1] - nums[l] == d) {
                        len++;
                        l--;
                    }

                    int r = i + 2;
                    while (r < n && nums[r] - nums[r - 1] == d) {
                        len++;
                        r++;
                    }

                    ans = Math.max(ans, len);
                }
            }

            if (i >= 2 && i + 1 < n) {
                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    int d = diff / 2;
                    if (nums[i - 1] - nums[i - 2] == d) {
                        ans = Math.max(ans, left[i - 1] + 1);
                    }
                    if (nums[i + 2] - nums[i + 1] == d) {
                        ans = Math.max(ans, right[i + 1] + 1);
                    }
                }
            }
        }

        return Math.min(n, ans);
    }
}

