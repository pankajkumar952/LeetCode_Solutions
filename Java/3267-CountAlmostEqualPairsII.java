import java.util.*;

class Solution {
    public int countPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        int ans = 0;

        for (int num : nums) {
            Set<Integer> possible = new HashSet<>();
            char[] arr = String.valueOf(num).toCharArray();

            generate(arr, 0, possible);

            for (int val : possible) {
                ans += freq.getOrDefault(val, 0);
            }

            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        return ans;
    }

    private void generate(char[] arr, int count, Set<Integer> set) {
        set.add(Integer.parseInt(new String(arr)));

        if (count == 2) {
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                generate(arr, count + 1, set);

                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
}
