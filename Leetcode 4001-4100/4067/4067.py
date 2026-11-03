# Leetcode 4067: Longest Subarray With Restricted Pair Sums
# https://leetcode.com/problems/longest-subarray-with-restricted-pair-sums/
# Solved on 3rd of November, 2026
class Solution:
    def maxSubarray(self, nums: list[int]) -> int:
        """
        Calculates the maximum length of a valid contiguous subarray such that
        no three distinct indices i, j, and k satisfy nums[i] + nums[j] == nums[k].

        Parameters:
            nums (List[int]): The input array of positive integer

        Returns:
            int: The maximum length of a valid contiguous subarray.
        """
        numsLength = len(nums)
        if numsLength <= 2:
            return numsLength

        maxLen = 0
        leftIndex = 0
        sumIndex = [-1] * 1005
        diffIndex = [-1] * 1005

        for rightIndex, currentVal in enumerate(nums):
            leftIndex = max(leftIndex, sumIndex[currentVal] + 1, diffIndex[currentVal] + 1)
            if rightIndex - leftIndex + 1 > maxLen:
                maxLen = rightIndex - leftIndex + 1

            for prevIndex in range(rightIndex):
                prevVal = nums[prevIndex]
                pairSum = prevVal + currentVal
                if pairSum <= 1000 and prevIndex > sumIndex[pairSum]:
                    sumIndex[pairSum] = prevIndex

                pairDiff = abs(currentVal - prevVal)
                if prevIndex > diffIndex[pairDiff]:
                    diffIndex[pairDiff] = prevIndex

        return maxLen