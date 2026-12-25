class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < n; i++) {
                int bit = 1;

                if ((mask & 1) != 0) bit ^= 1;
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) bit ^= 1;
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) bit ^= 1;
                if ((mask & 8) != 0 && i % 3 == 0) bit ^= 1;

                if (bit == 1) {
                    state |= (1 << i);
                }
            }

            set.add(state);
        }

        return set.size();
    }
}
