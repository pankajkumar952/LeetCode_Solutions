class Solution {
    public int add minimum(String word) {
        int count = 0;
        int prev = 'c';

        for (char ch : word.toCharArray()) {
            if (ch <= prev) {
                count += 3;
            }
            count += ch == 'a' ? 0 : ch == 'b' ? 1 : 2;
            prev = ch;
        }

        return count - word.length();
    }
}
