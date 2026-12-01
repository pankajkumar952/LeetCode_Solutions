
class Solution {
    public int minNumberOfFrogs(String croakOfFrogs) {
        int[] count = new int[5];

        int frogs = 0;
        int maxFrogs = 0;

        for (char ch : croakOfFrogs.toCharArray()) {
            if (ch == 'c') {
                count[0]++;
                frogs++;
                maxFrogs = Math.max(maxFrogs, frogs);
            } 
            else if (ch == 'r') {
                count[0]--;
                count[1]++;
            } 
            else if (ch == 'o') {
                count[1]--;
                count[2]++;
            } 
            else if (ch == 'a') {
                count[2]--;
                count[3]++;
            } 
            else if (ch == 'k') {
                count[3]--;
                frogs--;
            }

            for (int i = 0; i < 4; i++) {
                if (count[i] < 0) {
                    return -1;
                }
            }
        }

        if (frogs != 0 || count[0] != 0 || count[1] != 0 ||
            count[2] != 0 || count[3] != 0) {
            return -1;
        }

        return maxFrogs;
    }
}

