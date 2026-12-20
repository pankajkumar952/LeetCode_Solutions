
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long maxSum = 0;
        long minSum = 0;

        int[] stack = new int[n + 1];
        int top;

        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] < nums[i])) {
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                maxSum += (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack[++top] = i;
        }

        top = -1;
        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] > nums[i])) {
                int mid = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                minSum += (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack[++top] = i;
        }

        return maxSum - minSum;
    }
}
