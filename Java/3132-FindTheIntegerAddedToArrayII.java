
import java.util.*;

class Solution {
    public int minimumAddedInteger(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int n = nums1.length;

        for (int i = 2; i >= 0; i--) {
            int x = nums2[0] - nums1[i];

            int j = 0;
            int k = 0;

            while (k < n && j < nums2.length) {
                if (nums1[k] + x == nums2[j]) {
                    j++;
                }
                k++;
            }

            if (j == nums2.length) {
                return x;
            }
        }

        return 0;
    }
}
