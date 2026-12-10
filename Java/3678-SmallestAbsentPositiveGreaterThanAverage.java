import java.util.*;

class Solution {
    public int smallestAbsent(int[] nums) {
        int sum = 0;
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            sum += num;
            set.add(num);
        }

        int avg = sum / nums.length;
        int ans = Math.max(1, avg + 1);

        while (set.contains(ans)) {
            ans++;
        }

        return ans;
    }
}
