# Leetcode 2243: Calculate Digit Sum of a String
# https://leetcode.com/problems/calculate-digit-sum-of-a-string/
# Solved on 16th of November, 2026
class Solution:
    def digitSum(self, s: str, k: int) -> str:
        """
        Repeatedly divides a digit string into consecutive groups of size k,
        replaces each group with the string representation of its digit sum, and
        merges the groups until the string length is less than or equal to k.

        Args:
            s (str): A string consisting only of digits.
            k (int): The group size and maximum allowed final string length.

        Returns:
            str: The resulting digit string after all rounds are completed.
        """
        def calculateGroupSum(startIndex: int, endIndex: int) -> str:
            digitTotal = 0
            for charIndex in range(startIndex, endIndex):
                digitTotal += ord(currentStr[charIndex]) - 48
            return str(digitTotal)

        currentStr = s
        while len(currentStr) > k:
            strLength = len(currentStr)
            roundParts = []
            for groupStart in range(0, strLength, k):
                groupEnd = groupStart + k if groupStart + k < strLength else strLength
                roundParts.append(calculateGroupSum(groupStart, groupEnd))
            currentStr = "".join(roundParts)

        return currentStr