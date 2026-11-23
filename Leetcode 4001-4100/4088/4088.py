# Leetcode 4088: Difference Between Peaks and Valleys
# https://leetcode.com/problems/difference-netween-peaks-and-valleys/
# Solved on 23rd of November, 2026
class Solution:
    def peakValleyDifference(self, nums: list[int]) -> int:
        """
        Calculates the difference between the sum of all peak values and the sum of all valley values in an integer array.

        Args:
            nums (list[int]): An integer array of length at least 3.

        Returns:
            int: The sum of all strict local peak elements minus the sum of all strict local valley elements.
        """
        arrayLength = len(nums)
        netDifference = 0

        for currentIndex in range(1, arrayLength - 1):
            currentValue = nums[currentIndex]
            leftValue = nums[currentIndex - 1]
            rightValue = nums[currentIndex + 1]

            if currentValue > leftValue and currentValue > rightValue:
                netDifference += currentValue
            elif currentValue < leftValue and currentValue < rightValue:
                netDifference -= currentValue

        return netDifference