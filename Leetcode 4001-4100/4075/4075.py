# Leetcode 4075: Longest Resilient Subarray I
# https://leetcode.com/problems/longest-resilient-subarray-i/
# Solved on 11th of November, 2026
class Solution:
    def resilientSubarray(self, nums: list[int], k: int) -> int:
        """
        Finds the length of the longest resilient subarray where removing any single
        element leaves the remaining elements with a sum divisible by k.

        Parameters:
            nums (list[int]): An array of integers.
            k (int): Divisor integer for testing resilience.

        Returns:
            int: The length of the longest resilient subarray.
        """
        def computeGcd(firstVal: int, secondVal: int) -> int:
            while secondVal != 0:
                firstVal, secondVal = secondVal, firstVal % secondVal
            
            return firstVal

        maxResilientLength = 1
        currentStreak = 0
        currentRemainder = -1
        stepSize = 1

        for numVal in nums:
            remainderVal = numVal % k
            if remainderVal == currentRemainder:
                currentStreak += 1
            else:
                currentRemainder = remainderVal
                currentStreak = 1
                gcdVal = computeGcd(currentRemainder, k)
                stepSize = k // gcdVal

            validLength = 1 + ((currentStreak - 1) // stepSize) * stepSize
            if validLength > maxResilientLength:
                maxResilientLength = validLength

        return maxResilientLength
