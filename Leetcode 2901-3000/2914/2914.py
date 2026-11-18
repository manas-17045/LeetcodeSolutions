# Leetcode 2914: Minimum Number of Changes to Make Binary String Beautiful
# https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/
# Solved on 18th of November, 2026
class Solution:
    def minChanges(self, s: str) -> int:
        """
        Calculate the minimum number of character changes needed to make a binary string beautiful.

        Args:
            s (str): A 0-indexed binary string of even length containing only '0' and '1'.

        Returns:
            int: The minimum number of single-character modifications required.
        """
        stringLength = len(s)
        changeCount = 0

        for pairIndex in range(0, stringLength, 2):
            if s[pairIndex] != s[pairIndex + 1]:
                changeCount += 1

        return changeCount