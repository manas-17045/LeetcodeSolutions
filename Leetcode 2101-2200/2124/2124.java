// Leetcode 2124: Check if All A's Appears Before All B's
// https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
// Solved on 22nd of November, 2026
class Solution {
    /**
     * Checks whether every 'a' character appears before every 'b' character in the given string.
     *
     * @param s the input string consisting solely of 'a' and 'b' characters
     * @return true if all 'a's precede all 'b's, or false otherwise
     */
    public boolean checkString(String s) {
        int stringLength = s.length();
        for (int index = 1; index < stringLength; index++) {
            if (s.charAt(index - 1) == 'b' && s.charAt(index) == 'a') {
                return false;
            }
        }
        return true;
    }
}