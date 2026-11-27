// Leetcode 4092: Binary Digit Score
// https://leetcode.com/problems/binary-digit-score/
// Solved on 27th of November, 2026
class Solution {
    /**
     * Calculates the binary digit score of two integers by comparing the number
     * of set bits in their binary representations.
     *
     * @param a the first positive integer
     * @param b the second positive integer
     * @return the product of the set bit counts when the first count is greater
     *         than or equal to the second, or the integer quotient of the second
     *         count divided by the first otherwise
     */
    public int calculateScore(int a, int b) {
        int firstSetBits = Integer.bitCount(a);
        int secondSetBits = Integer.bitCount(b);
        if (firstSetBits >= secondSetBits) {
            return firstSetBits * secondSetBits;
        }
        return secondSetBits / firstSetBits;
    }
}