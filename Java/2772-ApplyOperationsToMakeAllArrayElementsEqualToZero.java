
class Solution {
    public boolean checkArray(int[] nums, int k) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            int current = nums[i] + active;

            if (current < 0) {
                return false;
            }

            if (current > 0) {
                if (i + k > n) {
                    return false;
                }

                active -= current;
                diff[i + k] += current;
            }
        }

        return true;
    }
}
