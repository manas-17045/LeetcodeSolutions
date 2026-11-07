# Leetcode 4072: Maximum Alternating Subarray Sum With One Deletion
# https://leetcode.com/problems/maximum-alternating-subarray-sum-with-one-deletion/
# Solved on 7th of November, 2026
class Solution:
    def maxAlternatingSum(self, nums: list[int]) -> int:
        """
        Calculates the maximum possible alternating sum of a subarray after deleting at most one element.

        Parameters:
            nums (list[int]): The input list of integers.

        Returns:
            int: The maximum alternating subarray sum achievable.
        """
        negativeInfinity = -float("inf")
        oddZero = negativeInfinity
        evenZero = negativeInfinity
        oddOne = negativeInfinity
        evenOne = negativeInfinity
        maxSum = negativeInfinity

        for currentNum in nums:
            newOddZero = max(currentNum, evenZero + currentNum)
            newEvenZero = oddZero - currentNum

            keptOddOne = evenOne + currentNum
            keptEvenOne = oddOne - currentNum

            deletedOddOne = oddZero
            deletedEvenOne = evenZero

            maxSum = max(maxSum, newOddZero, newEvenZero, keptOddOne, keptEvenOne)

            oddZero = newOddZero
            evenZero = newEvenZero
            oddOne = max(keptOddOne, deletedOddOne)
            evenOne = max(keptEvenOne, deletedEvenOne)

        return int(maxSum)