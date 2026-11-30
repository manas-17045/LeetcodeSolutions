# Leetcode 4095: Count Frequency Starcase Subarrays II
# https://leetcode.com/problems/count-frequency-staircase-subarrays-ii/
# Solved on 20th of November, 2026
class Solution:
    def countStaircase(self, nums: list[int]) -> int:
        """
        Count the number of frequency staircase subarrays in the given array.

        Args:
            nums (list[int]): The input list of integers.

        Returns:
            int: The total number of subarrays whose distinct values, ordered by
            first appearance, have frequencies 1, 2, ..., k.
        """
        arrayLength = len(nums)
        if arrayLength == 0:
            return 0

        posMap = {}
        idxInPos = [0] * arrayLength
        occLists = [None] * arrayLength

        for idx, val in enumerate(nums):
            occList = posMap.get(val)
            if occList is None:
                occList = [idx]
                posMap[val] = occList
            else:
                idxInPos[idx] = len(occList)
                occList.append(idx)
            occLists[idx] = occList

        prevNode = [-1] * arrayLength
        nextNode = [-1] * arrayLength
        headNode = -1
        totalCount = 0

        for leftIdx in range(arrayLength - 1, -1, -1):
            occList = occLists[leftIdx]
            baseIdx = idxInPos[leftIdx]
            occLen = len(occList)

            if baseIdx + 1 < occLen:
                oldNode = occList[baseIdx + 1]
                prevOld = prevNode[oldNode]
                nextOld = nextNode[oldNode]

                if prevOld != -1:
                    nextNode[prevOld] = nextOld
                else:
                    headNode = nextOld

                if nextOld != -1:
                    prevNode[nextOld] = prevOld

                maxR = oldNode - 1
            else:
                maxR = arrayLength - 1
            
            nextNode[leftIdx] = headNode
            if headNode != -1:
                prevNode[headNode] = leftIdx
            headNode = leftIdx

            totalCount += 1
            minR = leftIdx
            targetR = leftIdx
            distinctCount = 2
            currNode = nextNode[leftIdx]

            while currNode != -1:
                targetR += distinctCount
                if targetR > maxR:
                    break

                currOcc = occLists[currNode]
                currBase = idxInPos[currNode]
                reqIdx = currBase + distinctCount - 1
                currLen = len(currOcc)

                if reqIdx >= currLen:
                    break

                needR = currOcc[reqIdx]
                if needR > maxR:
                    break
                if needR > minR:
                    minR = needR

                if reqIdx + 1 < currLen:
                    forbidLimit =currOcc[reqIdx + 1] - 1
                    if forbidLimit < maxR:
                        maxR = forbidLimit

                if minR > maxR:
                    break

                if minR == targetR:
                    totalCount += 1

                distinctCount += 1
                currNode = nextNode[currNode]

        return totalCount