# Leetcode 4083: Minimum Deletions to Make Array Sharp
# https://leetcode.com/problems/minimum-deletions-to-make0array-sharp/
# Solved on 18th of November, 2026
class Solution:
    def minDeletions(self, nums: list[int]) -> int:
        """
        Calculate the minimum number of deletions required so that every pair of
        adjacent remaining elements has a non-zero bitwise XOR.

        Args:
            nums (list[int]): The input list of positive integers.

        Returns:
            int: The minimum number of elements to delete to make the array sharp.
        """
        deletionsCount = 0
        totalElements = len(nums)

        for currentIndex in range(1, totalElements):
            if (nums[currentIndex] ^ nums[currentIndex - 1]) == 0:
                deletions += 1

        return deletionsCount