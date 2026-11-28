# Leetcode 4093: Maximize Sum After At Most K Digit Rearrangements
# https://leetcode.com/problems/maximize-sum-after-at-most-k-digit-rearrangements/
# Solved on 28th of November, 2026
import heapq


class Solution:
    def maximizeSum(self, nums: list[int], k: int) -> int:
        """
        Compute the maximum array sum after at most k decimal digit rearrangements.

        Args:
            nums (list[int]): List of positive integers to selectively rearrange.
            k (int): Maximum number of elements whose decimal digits can be rearranged.

        Returns:
            int: Maximum achievable sum of the array after performing at most k operations.
        """
        def computeMaxGain(numValue: int) -> int:
            digitCounts = [0] * 10
            tempValue = numValue

            while tempValue > 0:
                digitCounts[tempValue % 10] += 1
                tempValue //= 10

            rearrangedValue = 0
            for digit in range(9, -1, -1):
                count = digitCounts[digit]
                while count > 0:
                    rearrangedValue = rearrangedValue * 10 + digit
                    count -= 1

            return rearrangedValue - numValue

        totalSum = 0
        minHeap = []

        for numValue in nums:
            totalSum += numValue
            gainValue = computeMaxGain(numValue)

            if gainValue > 0:
                if len(minHeap) < k:
                    heapq.heappush(minHeap, gainValue)
                elif gainValue > minHeap[0]:
                    heapq.heappush(minHeap, gainValue)

        return totalSum + sum(minHeap)