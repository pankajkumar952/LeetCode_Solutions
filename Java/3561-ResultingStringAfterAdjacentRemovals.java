class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = stack.length();

            if (n > 0) {
                char last = stack.charAt(n - 1);

                if (Math.abs(c - last) == 1 || Math.abs(c - last) == 25) {
                    stack.deleteCharAt(n - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}
