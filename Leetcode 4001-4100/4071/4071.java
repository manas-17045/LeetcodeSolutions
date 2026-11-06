// Leetcode 4071: Minimum Rotations to Dial a Number II
// https://leetcode.com/problems/minimum-rotations-to-dial-a-number-ii/
// Solved on 6th of November, 2026
class Solution {
    /**
     * Calculates the minimum total rotations needed to dial the given string of digits,
     * considering that at most one suffix of the string may be reversed before dialing.
     *
     * @param n the length of the string
     * @param s the string of digits to dial
     * @return the minimum total rotations required
     */
    public int minRotations(int n, String s) {
        int totalRotations = 0;
        int maxSavings = 0;
        char lastChar = s.charAt(n - 1);
        char prevChar = '0';

        for (int i = 0; i < n; i++) {
            char currChar = s.charAt(i);
            int diffOrig = Math.abs(currChar - prevChar);
            int origCost = Math.min(diffOrig, 10 - diffOrig);
            totalRotations += origCost;

            int diffNew = Math.abs(lastChar - prevChar);
            int newCost = Math.min(diffNew, 10 - diffNew);
            int saving = origCost - newCost;

            if (saving > maxSavings) {
                maxSavings = saving;
            }

            prevChar = currChar;
        }

        return totalRotations - maxSavings;
    }
}