# Leetcode 4090: Count Magical Substring Pairs I
# https://leetcode.com/problems/count-magical-substring-pairs-i/
# Solved on 25th of November, 2026
class Solution:
    def countMagicalPairs(self, s: str) -> int:
        """
        Counts triplets (i, j, k) where substrings s[i..j] and s[j + 1..k] have equal distinct character counts.

        Args:
            s (str): Input string consisting of lowercase English letters.

        Returns:
            int: Total number of magical substring pair triplets.
        """
        strLen = len(s)
        if strLen < 2:
            return 0

        def findNextPos(targetChar: str, startIdx: int) -> int:
            for scanIdx in range(startIdx, strLen):
                if s[scanIdx] == targetChar:
                    return scanIdx
            
            return strLen

        lastIndex = [-1] * 26
        seenRight = [False] * 26
        leftPositions = []
        rightPositions = []

        for idx in range(1, strLen):
            charCode = ord(s[idx] - 97)
            if not seenRight[charCode]:
                seenRight[charCode] = True
                rightPositions.append(idx)

        totalPairs = 0

        for splitIdx in range(strLen - 1):
            charCode = ord(s[splitIdx]) - 97
            prevPos = lastIndex[charCode]
            if prevPos != -1:
                leftPositions.remove(prevPos)
            lastIndex[charCode] = splitIdx
            leftPositions.insert(0, splitIdx)

            if splitIdx > 0:
                leavingChar = s[splitIdx]
                rightPositions.pop(0)
                nextPos = findNextPos(leavingChar, splitIdx + 1)
                if nextPos < strLen:
                    insertIdx = len(rightPositions)
                    for idx in range(len(rightPositions)):
                        if rightPositions[idx] > nextPos:
                            insertIdx = idx
                            break
                    rightPositions.insert(insertIdx, nextPos)

            maxDistinct = min(len(leftPositions), len(rightPositions))
            for distinctIdx in range(maxDistinct):
                leftNext = leftPositions[distinctIdx + 1] if distinctIdx + 1 < len(leftPositions) else -1
                rightNext = rightPositions[distinctIdx + 1] if distinctIdx + 1 < len(rightPositions) else strLen
                leftCount = leftPositions[distinctIdx] - leftNext
                rightCount = rightNext - rightPositions[distinctIdx]
                totalPairs += leftCount * rightCount

        return totalPairs