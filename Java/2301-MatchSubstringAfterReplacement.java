

class Solution {
    boolean[][] graph = new boolean[128][128];

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        for (char[] m : mappings) {
            graph[m[0]][m[1]] = true;
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {
            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {
                if (!canMatch(sub.charAt(j), s.charAt(i + j), new boolean[128])) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }

    private boolean canMatch(char from, char to, boolean[] visited) {
        if (from == to) return true;

        if (visited[from]) return false;

        visited[from] = true;

        for (int i = 0; i < 128; i++) {
            if (graph[from][i] && canMatch((char) i, to, visited)) {
                return true;
            }
        }

        return false;
    }
}
