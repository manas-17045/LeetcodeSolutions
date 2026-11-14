// Leetcode 4078: Three Fibonacci Sum
// https://leetcode.com/problems/three-fibonacci-sum/
// Solved on 14th of November, 2026
class Solution {
    /**
     * Determines whether a given integer can be represented as the sum of three
     * consecutive terms in the Fibonacci sequence.
     *
     * @param n the target positive integer to check
     * @return true if n equals the sum of three consecutive Fibonacci numbers, false otherwise
     */
    public boolean threeFibonacciSum(int n) {
        if (n % 2 != 0) {
            return false;
        }
        long half = n / 2L;
        long fiveHalfSquared = 5L * half * half;
        return isPerfectSquare(fiveHalfSquared + 4L) || isPerfectSquare(fiveHalfSquared - 4L);
    }

    private boolean isPerfectSquare(long value) {
        long root = (long) Math.sqrt(value);
        return root * root == value || (root + 1L) * (root + 1L) == value;
    }
}