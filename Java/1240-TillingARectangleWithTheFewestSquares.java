
import java.util.*;

class Solution {
    Map<String, Integer> memo = new HashMap<>();

    public int tilingRectangle(int n, int m) {
        if (n == m) return 1;

        int[] heights = new int[m];
        return dfs(heights, n, m);
    }

    private int dfs(int[] heights, int n, int m) {
        String key = Arrays.toString(heights);

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int minHeight = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < m; i++) {
            if (heights[i] < minHeight) {
                minHeight = heights[i];
                index = i;
            }
        }

        if (minHeight == n) {
            return 0;
        }

        int end = index;

        while (end < m && heights[end] == minHeight) {
            end++;
        }

        int maxSize = Math.min(end - index, n - minHeight);
        int result = Integer.MAX_VALUE;

        for (int size = maxSize; size >= 1; size--) {
            for (int i = index; i < index + size; i++) {
                heights[i] += size;
            }

            result = Math.min(result, 1 + dfs(heights, n, m));

            for (int i = index; i < index + size; i++) {
                heights[i] -= size;
            }
        }

        memo.put(key, result);
        return result;
    }
}

