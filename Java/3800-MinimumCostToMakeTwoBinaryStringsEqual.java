class Solution {
    public long minimumCost(String s, String t, int flipCost, int swapCost, int crossCost) {
        long[] diff = new long[2];

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != t.charAt(i)) {
                diff[s.charAt(i) - '0']++;
            }
        }

        long mn = Math.min(diff[0], diff[1]);
        long mx = Math.max(diff[0], diff[1]);

        long f = flipCost;
        long sw = swapCost;
        long cr = crossCost;

        long ans = mn * Math.min(sw, 2 * f);

        long remaining = mx - mn;

        ans += (remaining / 2) * Math.min(cr + sw, 2 * f);

        ans += (remaining % 2) * f;

        return ans;
    }
}
