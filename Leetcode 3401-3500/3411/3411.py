# Leetcode 3411: Maximum Subarray With Equal Products
# https://leetcode.com/problems/maximum-subarray-with-equal-products/
# Solved in 24th of November, 2026
class Solution:
    def maxLength(self, nums: list[int]) -> int:
        """
        Finds the maximum length of a contiguous subarray whose element product
        equals the product of its greatest common divisor and least common multiple.

        Args:
            nums (List[int]): A list of positive integers.

        Returns:
            int: The length of the longest product-equivalent subarray.
        """
        def computeGcd(firstVal: int, secondVal: int) -> int:
            while secondVal != 0:
                firstVal, secondVal = secondVal, firstVal % secondVal
            return firstVal

        arrayLen = len(nums)
        maxLen = 2
        leftIdx = 0
        windowProd = 1

        for rightIdx in range(arrayLen):
            currVal = nums[rightIdx]
            while computeGcd(windowProd, currVal) > 1:
                windowProd //= nums[leftIdx]
                leftIdx += 1
            windowProd *= currVal
            currLen = rightIdx - leftIdx + 1
            if currLen > maxLen:
                maxLen = currLen

        return maxLen