// Leetcode 4070: Minimum Rotations to Dial a Number I
// https://leetcode.com/problems/minimum-otations-to-dial-a-number-i/
// Solved on 5th of November, 2026
class Solution {
    /**
     * Calculates the minimum total number of rotations required to dial
     * all digits in the given string on a circular 0-9 dial starting at 0.
     *
     * @param s the string representing the sequence of digits to dial
     * @return the minimum total rotations needed
     */
    public int minRotations(String s) {
        int totalRotations = 0;
        int currentDigit = 0;

        for (int i = 0; i < s.length(); i++) {
            int targetDigit = s.charAt(i) - '0';
            int diff = Math.abs(targetDigit - currentDigit);
            totalRotations += Math.min(diff, 10 - diff);
            currentDigit = targetDigit;
        }

        return totalRotations;
    }
}