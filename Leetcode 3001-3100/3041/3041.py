# Leetcode 3041: Maximize Consecutive Elements in an Array After Modification
# https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/
# Solved on 20th of November, 2026
class Solution:
    def maxSelectedElements(self, nums: list[int]) -> int:
        """
        Find the maximum number of consecutive elements that can be selected
        from the array after optionally increasing each element by at most 1.

        Parameters:
            nums (List[int]): A 0-indexed list of positive integers.

        Returns:
            int: The maximum length of a consecutive sequence that can be formed.
        """
        nums.sort()
        dpMap = {}
        maxLen = 0

        for currNum in nums:
            incLen = dpMap.get(currNum, 0) + 1
            keepLen = dpMap.get(currNum - 1, 0) + 1
            dpMap[currNum + 1] = incLen
            dpMap[currNum] = keepLen

            if incLen > maxLen:
                maxLen = incLen
            if keepLen > maxLen:
                maxLen = keepLen

        return maxLen