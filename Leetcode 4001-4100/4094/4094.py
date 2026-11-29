# Leetcode 4094: Count Frequency Staircase Subarrays I
# https://leetcode.com/problems/count-frequency-staircase-subarrays-i/
# Solved on 29th of November, 2026
class Solution:
    def countStaircase(self, nums: list[int]) -> int:
        """
        Counts the number of contiguous subarrays in which the distinct values,
        ordered by their first appearance, have frequencies equal to 1, 2, ..., k.

        Args:
            nums (list[int]): The input list of positive integers.

        Returns:
            int: The total count of frequency staircase subarrays.
        """
        arrayLength = len(nums)
        totalSubarrays = 0

        for leftIndex in range(arrayLength):
            freqMap = {}
            rankMap = {}
            distinctCount = 0
            mismatchCount = 0
            remainingLength = arrayLength - leftIndex

            for rightIndex in range(leftIndex, arrayLength):
                currentVal = nums[rightIndex]

                if currentVal not in rankMap:
                    distinctCount += 1
                    if distinctCount * (distinctCount + 1) // 2 > remainingLength:
                        break
                    rankMap[currentVal] = distinctCount
                    freqMap[currentVal] = 1
                    if distinctCount > 1:
                        mismatchCount += 1
                else:
                    currentFreq = freqMap[currentVal] + 1
                    requiredRank = rankMap[currentVal]
                    if currentFreq > requiredRank:
                        break
                    freqMap[currentVal] = currentFreq
                    if currentFreq == requiredRank:
                        mismatchCount -= 1

                if mismatchCount == 0:
                    totalSubarrays += 1

        return totalSubarrays