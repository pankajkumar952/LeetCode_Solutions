
import java.util.*;

class Solution {
    public int countPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int ans = 0;

        for (int num : nums) {
            String s = String.format("%07d", num);
            Set<Integer> seen = new HashSet<>();

            char[] arr = s.toCharArray();

            generate(arr, 0, seen);

            for (int val : seen) {
                ans += freq.getOrDefault(val, 0);
            }

            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        return ans;
    }

    private void generate(char[] arr, int swaps, Set<Integer> seen) {
        seen.add(Integer.parseInt(new String(arr)));

        if (swaps == 2) {
            return;
        }

        for (int i = 0; i < 7; i++) {
            for (int j = i + 1; j < 7; j++) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                generate(arr, swaps + 1, seen);

                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
}
