# Leetcode 453: Minimum Moves to Equal Array Elements
# https://leetcode.com/problems/minimum-moves-to-equal-array-elements/
# Solved on 1st of November, 2026
class Solution:
    def minMoves(self, nums: list[int]) -> int:
        """
        Calculates the minimum number of moves required to make all array elements equal.

        Parameters:
            nums (list[int]): A list of integers to equalize.

        Returns:
            int: The minimum number of moves required.
        """
        minVal = min(nums)
        totalSum = sum(nums)
        arrayLength = len(nums)

        return totalSum - arrayLength * minVal