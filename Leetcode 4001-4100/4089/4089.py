# Leetcode 4089: Count Subarrays With Loose Bounds
# https://leetcode.com/problems/count-subarrays-with-loose-bounds/
# Solved on 24th of November, 2026
class Solution:
    def countSubarrays(self, nums: list[int], minK: int, maxK: int) -> int:
        """
        Count contiguous subarrays whose elements all lie within [minK, maxK].

        Args:
            nums (list[int]): The input array of integers.
            minK (int): The inclusive lower bound for valid subarray elements.
            maxK (int): The inclusive upper bound for valid subarray elements.

        Returns:
            int: The total number of loose-bound subarrays in nums.
        """
        totalSubarrays = 0
        currentLength = 0

        for num in nums:
            if minK <= num <= maxK:
                currentLength += 1
                totalSubarrays += currentLength
            else:
                currentLength = 0

        return totalSubarrays