# Leetcode 4076: Longest Resilient Subarray II
# https://leetcode.com/problems/longest-resilient-subarray-ii/
# Solved on 12th of November, 2026
class Solution:
    def resilientSubarray(self, nums: list[int], k: int) -> int:
        """
        Finds the length of the longest contiguous subarray in which removing
        any single element leaves a remaining sum divisible by k.

        Args:
            nums (list[int]): A list of positive integers.
            k (int): The positive integer divisor.

        Returns:
            int: The length of the longest resilient subarray.
        """
        def computeGcd(firstVal: int, secondVal: int) -> int:
            while secondVal != 0:
                firstVal, secondVal = secondVal, firstVal % secondVal

            return firstVal

        maxLength = 1
        runLength = 0
        prevRemainder = -1
        stepSize = 1

        for currNum in nums:
            currRemainder = currNum % k
            if currRemainder == prevRemainder:
                runLength += 1
            else:
                prevRemainder = currRemainder
                runLength = 1
                stepSize = k // computeGcd(currRemainder, k)

            validLength = 1 + ((runLength - 1) // stepSize) * stepSize
            if validLength > maxLength:
                maxLength = validLength

        return maxLength