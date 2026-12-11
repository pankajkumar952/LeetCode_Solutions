
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0, j = 0;
        boolean replaced = false;

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
                j++;
            } else if (!replaced) {
                replaced = true;
                i++;
                j++;
            } else {
                j++;
            }
        }

        return i == s.length();
    }
}
