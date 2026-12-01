
import java.util.Arrays;

class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
        Arrays.sort(nums);

        int n = nums.length;
        int mid = n / 2;

        long operations = 0;

        if (nums[mid] > k) {
            for (int i = mid; i < n; i++) {
                if (nums[i] > k) {
                    operations += (long) nums[i] - k;
                }
            }
        } else {
            for (int i = 0; i <= mid; i++) {
                if (nums[i] < k) {
                    operations += (long) k - nums[i];
                }
            }
        }

        return operations;
    }
}

