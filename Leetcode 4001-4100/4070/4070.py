# Leetcode 4070: Minimum Rotations to Dial a Number I
# https://leetcode.com/problems/minimum-rotations-to-dial-anumber-i/
# Solved on 5th of November, 2026
class Solution:
    def minRotations(self, s: str) -> int:
        """
        Calculates the minimum total rotations needed to dial every digit of a string on a circular dial.

        Parameters:
            s (str): A string consisting of digits to dial in sequential order.

        Returns:
            int: The minimum total number of dial rotations required.
        """
        totalRotations = 0
        currentPosition = 0

        for charDigit in s:
            targetDigit = int(charDigit)
            digitDiff = abs(currentPosition - targetDigit)
            totalRotations += min(digitDiff, 10 - digitDiff)
            currentPosition = targetDigit

        return totalRotations