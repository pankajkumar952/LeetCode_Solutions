class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            count += diff[i];

            if (count == 0) {
                ans++;
                count = 1;
                if (i + 1 < n) {
                    count = 1;
                }
                if (i + 2 <= n) {
                    diff[i + 2]--;
                }
            }
        }

        return ans;
    }
}
