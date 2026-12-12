
import java.util.*;

class Solution {
    public long maximumProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        long max = Long.MIN_VALUE;

        max = Math.max(max, (long) 105 * nums[n - 1] * nums[n - 2]);
        max = Math.max(max, (long) -105 * nums[0] * nums[1]);

        max = Math.max(max, (long) 105 * nums[0] * nums[n - 1]);
        max = Math.max(max, (long) -105 * nums[0] * nums[n - 1]);

        return max;
    }
}
