

import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        Collections.sort(list);

        int deletions = 0;
        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
