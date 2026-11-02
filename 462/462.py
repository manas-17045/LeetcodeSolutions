# Leetcode 462: Minimum Moves to Equal Array Elements II
# https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/
# Solved on 2nd of November, 2026
class Solution:
    def minMoves2(self, nums: list[int]) -> int:
        """
        Calculates the minimum number of moves required to make all array elements equal.

        Parameters:
            nums (list[int]): An integer array to equalize.

        Returns:
            int: The minimum total number of moves.
        """
        targetIndex = len(nums) // 2
        leftBound = 0
        rightBound = len(nums) - 1

        while leftBound <= rightBound:
            midIndex = (leftBound + rightBound) // 2
            pivotValue = nums[midIndex]
            lessPointer = leftBound
            greaterPointer = rightBound
            currentPointer = leftBound

            while currentPointer <= greaterPointer:
                if nums[currentPointer] < pivotValue:
                    nums[lessPointer], nums[currentPointer] = nums[currentPointer], nums[lessPointer]
                    lessPointer += 1
                    currentPointer += 1
                elif nums[currentPointer] > pivotValue:
                    nums[greaterPointer], nums[currentPointer] = nums[currentPointer], nums[greaterPointer]
                    greaterPointer -= 1
                else:
                    currentPointer += 1

            if targetIndex < lessPointer:
                rightBound = lessPointer - 1
            elif targetIndex > greaterPointer:
                leftBound = greaterPointer + 1
            else:
                break

        medianValue = nums[targetIndex]
        totalMoves = 0

        for elementValue in nums:
            totalMoves += abs(elementValue - medianValue)

        return totalMoves