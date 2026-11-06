# Leetcode 4071: Minimum Rotations to Dial a Number II
# https://;leetcode.com/problems/minimum-rotations-to-dial-a-number-ii/
# Solved on 6th of November, 2026
class Solution:
    def minRotations(self, n: int, s: str) -> int:
        """
        Calculate the minimum total rotations required to dial the string after optimally reversing at most one suffix.

        Parameters:
            n (int): The length of the string s.
            s (str): The string of digits to dial.

        Returns:
            int: The minimum total number of rotations.
        """
        def getDistance(digitA: int, digitB: int) -> int:
            diffVal = abs(digitA - digitB)
            return min(diffVal, 10 - diffVal)

        lastDigit = int(s[-1])
        totalRotations = 0
        maxSavings = 0
        prevDigit = 0

        for charIndex in range(n):
            currDigit = int(s[charIndex])
            originalDistance = getDistance(prevDigit, currDigit)
            reversedDistance = getDistance(prevDigit, lastDigit)
            totalRotations += originalDistance
            savings = originalDistance - reversedDistance
            if savings > maxSavings:
                maxSavings = savings
            prevDigit = currDigit

        return totalRotations - maxSavings