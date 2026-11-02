# Leetcode 4066: Maximum Equal Adjacent Pairs After at Most One Replacement
# https://leetcode.com/problems/maximum-equal-adjacent-pairs-after-at-most-one-replacement/
# Solved on 2nd of November, 2026
class Solution:
    def maxEqualAdjacentPairs(self, nums: list[int]) -> int:
        """
        Calculates the maximum number of equal adjacent pairs possible
        after replacing all occurrences of at most one value with another.

        Parameters:
            nums (list[int]): A list of integers representing the array.

        Returns:
            int: The maximum number of equal adjacent pairs achievable.
        """
        alreadyEqualCount = 0
        pairFrequencies = {}
        maxAdditionalPairs = 0

        for pairIndex in range(len(nums) - 1):
            firstVal = nums[pairIndex]
            secondVal = nums[pairIndex - 1]

            if firstVal == secondVal:
                alreadyEqualCount += 1
            else:
                if firstVal > secondVal:
                    normalizedPair = (secondVal, firstVal)
                else:
                    normalizedPair = (firstVal, secondVal)

                currentFrequency = pairFrequencies.get(normalizedPair, 0) + 1
                pairFrequencies[normalizedPair] = currentFrequency
                if currentFrequency > maxAdditionalPairs:
                    maxAdditionalPairs = currentFrequency

        return alreadyEqualCount + maxAdditionalPairs