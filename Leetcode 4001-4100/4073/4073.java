// Leetcode 4073: Count Good Strings
// https://leetcode.com/problems/count-good-strings/
// Solved on 8th of November, 2026
class Solution {
    /**
     * Calculates the number of good strings of a given length.
     * The problem reduces to finding twice the nth Fibonacci number modulo 10^9 + 7.
     * An iterative fast doubling algorithm is utilized to compute the result optimally.
     *
     * @param n the length of the strings to form
     * @return the total number of valid good strings modulo 10^9 + 7
     */
    public int countGoodStrings(long n) {
        long currentFib = 0;
        long nextFib = 1;
        long modValue = 1000000007;

        for (int i = 63 - Long.numberOfLeadingZeros(n); i >= 0; i--) {
            long doubleCurrentFib = (currentFib * ((2 * nextFib % modValue - currentFib + modValue) % modValue)) % modValue;
            long doubleNextFib = (currentFib * currentFib % modValue + nextFib * nextFib % modValue) % modValue;

            if (((n >> i) & 1) == 1) {
                currentFib = doubleNextFib;
                nextFib = (doubleCurrentFib + doubleNextFib) % modValue;
            } else {
                currentFib = doubleCurrentFib;
                nextFib = doubleNextFib;
            }
        }

        return (int) ((currentFib * 2) % modValue);
    }
}