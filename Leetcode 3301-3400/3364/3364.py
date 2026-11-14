# Leetcode 3364: Minimum Positive Sum Subarray
# https://leeetcode.com/problems/minimum-positive-sum-subarray/
# Solved on 14th of November, 2026
class Solution:
    def minimumSumSubarray(self, nums: list[int], l: int, r: int) -> int:
        """
        Finds the minimum positive sum of a contiguous subarray with length between l and r.

        Args:
            nums (List[int]): The input array of integers.
            l (int): The minimum allowed subarray length.
            r (int): The maximum allowed subarray length.

        Returns:
            int: The minimum positive subarray sum within the length bounds, or -1 if none exists.
        """
        arrayLen = len(nums)
        prefixSums = [0] * (arrayLen + 1)
        for idx in range(arrayLen):
            prefixSums[idx + 1] = prefixSums[idx] + nums[idx]

        sortedUnique = sorted(set(prefixSums))
        uniqueCount = len(sortedUnique)
        negInf = float('-inf')
        segTree = [negInf] * (2 * uniqueCount)
        freqCount = [0] * uniqueCount

        def findRank(targetVal: int) -> int:
            low = 0
            high = uniqueCount - 1
            while low <= high:
                mid = (low + high) // 2
                if sortedUnique[mid] == targetVal:
                    return mid
                elif sortedUnique[mid] < targetVal:
                    low = mid + 1
                else:
                    high = mid - 1
            return low

        def updateTree(index: int, value: float) -> None:
            treePos = index + uniqueCount
            segTree[treePos] = value
            while treePos > 1:
                treePos >>= 1
                leftVal = segTree[treePos << 1]
                rightVal = segTree[(treePos << 1) | 1]
                segTree[treePos] = leftVal if leftVal > rightVal else rightVal

        def queryMax(leftIdx: int, rightIdx: int) -> float:
            bestVal = negInf
            leftPos = leftIdx + uniqueCount
            rightPos = rightIdx + uniqueCount
            while leftPos < rightPos:
                if leftPos & 1:
                    if segTree[leftPos] > bestVal:
                        bestVal = segTree[leftPos]
                    leftPos += 1
                if rightPos & 1:
                    rightPos -= 1
                    if segTree[rightPos] > bestVal:
                        bestVal = segTree[rightPos]
                leftPos >>= 1
                rightPos >>= 1
            return bestVal

        minPositiveSum = float('inf')

        for endIdx in range(l, arrayLen + 1):
            addIdx = endIdx - l
            addRank = findRank(prefixSums[addIdx])
            freqCount[addRank] += 1
            if freqCount[addRank] == 1:
                updateTree(addRank, prefixSums[addIdx])

            remIdx = endIdx - r - 1
            if remIdx >= 0:
                remRank = findRank(prefixSums[remIdx])
                freqCount[remRank] -= 1
                if freqCount[remRank] == 0:
                    updateTree(remRank, negInf)

            targetRank = findRank(prefixSums[endIdx])
            bestPrev = queryMax(0, targetRank)
            if bestPrev > negInf:
                candidateSum = prefixSums[endIdx] - int(bestPrev)
                if candidateSum < minPositiveSum:
                    minPositiveSum = candidateSum

        return -1 if minPositiveSum == float('inf') else int(minPositiveSum)