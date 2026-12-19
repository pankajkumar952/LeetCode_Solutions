

class Solution {
    public long removeZeros(long n) {
        long result = 0;
        long place = 1;

        while (n > 0) {
            long digit = n % 10;
            
            if (digit != 0) {
                result += digit * place;
                place *= 10;
            }

            n /= 10;
        }

        return result;
    }
}
