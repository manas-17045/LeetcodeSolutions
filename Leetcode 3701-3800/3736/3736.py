# Leetcode 3736: Minimum Moves to Equal Array Elements III
# https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/
# Solved on 3rd of November, 2026
class Solution:
    def minMoves(self, nums: list[int]) -> int:
        """
        Calculates the minimum total moves required to make all elements in an array equal by incrementing values.

        Parameters:
            nums (List[int]): The array of integers.

        Returns:
            int: The minimum total number of increment moves.
        """
        maxValue = max(nums)
        totalSum = sum(nums)
        elementCount = len(nums)

        return (maxValue * elementCount) - totalSum