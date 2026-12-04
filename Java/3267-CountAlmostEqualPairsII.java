import java.util.*;

class Solution {
    public int countPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int ans = 0;

        for (int num : nums) {
            Set<Integer> possible = new HashSet<>();
            char[] digits = String.valueOf(num).toCharArray();

            generate(digits, 0, possible);

            for (int val : possible) {
                ans += freq.getOrDefault(val, 0);
            }

            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        return ans;
    }

    private void generate(char[] digits, int swaps, Set<Integer> set) {
        set.add(Integer.parseInt(new String(digits)));

        if (swaps == 2) {
            return;
        }

        for (int i = 0; i < digits.length; i++) {
            for (int j = i + 1; j < digits.length; j++) {
                swap(digits, i, j);

                generate(digits, swaps + 1, set);

                swap(digits, i, j);
            }
        }
    }

    private void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
