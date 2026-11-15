# Leetcode 1524: Number of Sub-arrays With Odd Sum
# https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/
# Solved on 15th of November, 2026
class Solution:
    def numOfSubarrays(self, arr: list[int]) -> int:
        """
        Calculate the total number of contiguous subarrays with an odd sum.

        Args:
            arr (list[int]): A list of integers.

        Returns:
            int: The count of subarrays having an odd sum, modulo 10^9 + 7.
        """
        modVal = 10 ** 9 + 7
        evenCount = 1
        oddCount = 0
        prefixParity = 0
        totalCount = 0

        for num in arr:
            prefixParity = (prefixParity + num) % 2

            if prefixParity == 1:
                totalCount = (totalCount + evenCount) % modVal
                oddCount += 1
            else:
                totalCount = (totalCount + oddCount) % modVal
                evenCount += 1
        
        return totalCount