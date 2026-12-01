
import java.util.Arrays;

class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
        Arrays.sort(nums);

        int mid = nums.length / 2;
        long operations = 0;

        if (nums[mid] < k) {
            for (int i = mid; i < nums.length; i++) {
                if (nums[i] < k) {
                    operations += (long) k - nums[i];
                }
            }
        } else {
            for (int i = 0; i <= mid; i++) {
                if (nums[i] > k) {
                    operations += (long) nums[i] - k;
                }
            }
        }

        return operations;
    }
}
