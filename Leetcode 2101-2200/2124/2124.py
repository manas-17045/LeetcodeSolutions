# Leetcode 2124: Check if All A's Appears Before All B's
# https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
# Solved on 22nd of November, 2026
class Solution:
    def checkString(self, s: str) -> bool:
        """
        Determine whether all occurrences of 'a' precede all occurrences of 'b' in a string.

        Args:
            s (str): A string consisting solely of lowercase characters 'a' and 'b'.

        Returns:
            bool: True if every 'a' appears before every 'b' in the string, False otherwise.
        """
        seenB = False

        for currentChar in s:
            if currentChar == 'b':
                seenB = True
            elif seenB:
                return False

        return True