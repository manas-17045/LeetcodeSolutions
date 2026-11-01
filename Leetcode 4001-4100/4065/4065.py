# Leetcode 4065: Rearrange Array by Removing Distinct Values
# https://leetcode.com/problems/rearrange-array-by-removing-distinct-values/
# Solved on 1st of November, 2026
class Solution:
    def rearrangeArray(self, nums: list[int]) -> list[int]:
        """
        Rearranges an array by repeatedly removing one occurrence of each
        distinct value and appending them in ascending order.

        Parameters:
            nums (list[int]): The input list of integers.

        Returns:
            list[int]: The rearranged list of integers.
        """
        maxValue = max(nums)
        frequencyList = [0] * (maxValue + 1)
        for numValue in nums:
            frequencyList[numValue] += 1

        roundBuckets = []
        for currentValue in range(1, maxValue + 1):
            valueCount = frequencyList[currentValue]
            if valueCount > 0:
                while len(roundBuckets) < valueCount:
                    roundBuckets.append([])
                for roundIndex in range(valueCount):
                    roundBuckets[roundIndex].append(currentValue)

        rearrangedResult = []
        for singleBucket in roundBuckets:
            rearrangedResult.extend(singleBucket)

        return rearrangedResult