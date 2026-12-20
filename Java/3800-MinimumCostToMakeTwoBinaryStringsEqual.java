

class Solution {
    public long minimumCost(String s, String t, int flipCost, int swapCost, int crossCost) {
        int n = s.length();
        long mismatch = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != t.charAt(i)) {
                mismatch++;
            }
        }

        if (mismatch == 0) {
            return 0;
        }

        long flip = flipCost;
        long swap = swapCost;
        long cross = crossCost;

        long pairCost = Math.min(2 * flip, Math.min(2 * swap, 2 * cross));
        long ans = (mismatch / 2) * pairCost;

        if (mismatch % 2 == 1) {
            ans += flip;
        }

        return ans;
    }
}
