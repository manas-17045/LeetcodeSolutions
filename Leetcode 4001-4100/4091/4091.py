# Leetcode 4091: Count Magical Substring Pairs II
# https://leetcode.com/problems/count-magical-substring-pairs-ii/
# Solved on 26th of November, 2026
class Solution:
    def countMagicalPairs(self, s: str) -> int:
        """
        Counts the number of magical substring pairs (s1, s2) formed by splitting
        the string at every valid triplet of indices (i, j, k) such that s1 and s2
        contain the exact same number of distinct characters.

        Args:
            s (str): The input string consisting of lowercase English letters.

        Returns:
            int: The total number of valid triplets (i, j, k) forming magical pairs.
        """
        strLen = len(s)
        nextPos = [strLen] * strLen
        lastSeen = [strLen] * 26

        for idx in range(strLen - 1, -1, -1):
            charIdx = ord(s[idx]) - 97
            nextPos[idx] = lastSeen[charIdx]
            lastSeen[charIdx] = idx

        rightList = sorted(pos for pos in lastSeen if pos < strLen)
        leftList = []
        leftLast = [-1] * 26
        totalPairs = 0

        for splitIdx in range(strLen - 1):
            charIdx = ord(s[splitIdx]) - 97
            prevIdx = leftLast[charIdx]

            if prevIdx != -1:
                leftList.remove(prevIdx)

            leftList.insert(0, splitIdx)
            leftLast[charIdx] = splitIdx

            rightList.pop(0)
            nextIdx = nextPos[splitIdx]

            if nextIdx < strLen:
                insertPos = len(rightList)
                while insertPos > 0 and rightList[insertPos - 1] > nextIdx:
                    insertPos -= 1
                rightList.insert(insertPos, nextIdx)

            leftCount = len(leftList)
            rightCount = len(rightList)
            limit = leftCount if leftCount < rightCount else rightCount

            for distinctIdx in range(limit):
                leftBound = leftList[distinctIdx + 1] if distinctIdx + 1 < leftCount else -1
                rightBound = rightList[distinctIdx + 1] if distinctIdx + 1 < rightCount else strLen
                leftGap = leftList[distinctIdx] - leftBound
                rightGap = rightBound - rightList[distinctIdx]
                totalPairs += leftGap * rightGap

        return totalPairs