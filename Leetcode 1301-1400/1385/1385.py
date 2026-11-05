# Leetcode 1385: Find the Distance Value Between Two Arrays
# https://leetcode.com/problems/find-the-distance-value-between-two-arrays/
# Solved on 5th of November, 2026
class Solution:
    def findTheDistanceValue(self, arr1: list[int], arr2: list[int], d: int) -> int:
        """
        Computes the distance value between two integer arrays.

        Parameters:
            arr1 (list[int]): The primary list of integers.
            arr2 (list[int]): The reference list of integers.
            d (int): The integer distance threshold.

        Returns:
            int: The number of elements in arr1 that do not have any element in arr2 within distance d.
        """
        sortedArr2 = sorted(arr2)
        validCount = 0

        for currentVal in arr1:
            leftBound = currentVal - d
            rightBound = currentVal + d
            lowIdx = 0
            highIdx = len(sortedArr2) - 1
            hasInRange = False

            while lowIdx <= highIdx:
                midIdx = (lowIdx + highIdx) // 2
                if leftBound <= sortedArr2[midIdx] <= rightBound:
                    hasInRange = True
                    break
                elif sortedArr2[midIdx] < leftBound:
                    lowIdx = midIdx + 1
                else:
                    highIdx = midIdx - 1

            if not hasInRange:
                validCount += 1
        
        return validCount