# Leetcode 4074: Maximum Product Pair With Target Sum
# https://leetcode.com/problems/maximum-product-pair-with-target-sum/
# Solved on 10th of November, 2026
class Solution:
    def maxProductPair(self, nums: list[int], target: int) -> list[int]:
        """
        Finds a pair of distinct indices (i, j) such that nums[i] + nums[j] == target,
        nums[i] > nums[j], and the product nums[i] * nums[j] is maximized.

        Parameters:
            nums (list[int]): The list of input integers.
            target (int): The target sum for the pair.

        Returns:
            list[int]: The pair of indices [i, j] with nums[i] > nums[j] having the maximum product, or [-1, -1] if no such pair exists.
        """
        valueToIndex = {}
        maxProduct = None
        bestPair = [-1, -1]

        for currentIndex, currentNum in enumerate(nums):
            complementNum = target - currentNum

            if complementNum in valueToIndex and currentNum != complementNum:
                currentProduct = currentNum * complementNum

                if maxProduct is None or currentProduct > maxProduct:
                    maxProduct = currentProduct
                    if currentNum > complementNum:
                        bestPair = [currentIndex, valueToIndex[complementNum]]
                    else:
                        bestPair = [valueToIndex[complementNum], currentIndex]

            if currentNum not in valueToIndex:
                valueToIndex[currentNum] = currentIndex

        return bestPair