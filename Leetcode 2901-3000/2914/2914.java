// Leetcode 2914: Minimum Number of Changes to Make Binary String Beautiful
// https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/
// Solved on 18th of November, 2026
class Solution {
    /**
     * Calculates the minimum number of character changes required to make
     * the given even-length binary string beautiful, such that it can be
     * partitioned into even-length substrings of identical characters.
     *
     * @param s the 0-indexed binary string of even length
     * @return the minimum number of changes needed to make the string beautiful
     */
    public int minChanges(String s) {
        int changesCount = 0;
        int stringLength = s.length();

        for (int index = 0; index < stringLength; index += 2) {
            if (s.charAt(index) != s.charAt(index + 1)) {
                changesCount++;
            }
        }

        return changesCount;
    }
}