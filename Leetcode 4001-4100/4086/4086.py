# Leetcode 4086: Minimum Interval Selection to Cover Target Intervals
# https://leetcode.com/problems/minimum-interval-selection-to-cover-target-intervals/
# Solved on 22nd of November, 2026
class Solution:
    def minSelection(self, availableIntervals: list[list[int]], targetIntervals: list[list[int]]) -> int:
        """
        Finds the minimum number of intervals from availableIntervals needed
        to cover every real point in all intervals of targetIntervals.

        Args:
            availableIntervals (List[List[int]]): List of closed intervals [start, end] available for selection.
            targetIntervals (List[List[int]]): List of closed intervals [start, end] that must be completely covered.

        Returns:
            int: The minimum number of selected intervals required, or -1 if full coverage is impossible.
        """
        targetIntervals.sort()
        availableIntervals.sort()

        mergedTargets = []
        for targetStart, targetEnd in targetIntervals:
            if not mergedTargets or targetStart > mergedTargets[-1][1]:
                mergedTargets.append([targetStart, targetEnd])
            elif targetEnd > mergedTargets[-1][1]:
                mergedTargets[-1][1] = targetEnd

        availIdx = 0
        availLen = len(availableIntervals)
        maxReach = -1
        coveredUntil = -1
        selectedCount = 0

        for targetStart, targetEnd in mergedTargets:
            if coveredUntil >= targetEnd:
                continue

            if coveredUntil < targetStart:
                while availIdx < availLen and availableIntervals[availIdx][0] <= targetStart:
                    if availableIntervals[availIdx][1] > maxReach:
                        maxReach = availableIntervals[availIdx][1]
                    availIdx += 1

                if maxReach < targetStart or (targetStart < targetEnd and maxReach <= targetStart):
                    return -1

                selectedCount += 1
                coveredUntil = maxReach

            while coveredUntil < targetEnd:
                while availIdx < availLen and availableIntervals[availIdx][0] <= coveredUntil:
                    if availableIntervals[availIdx][1] > maxReach:
                        maxReach = availableIntervals[availIdx][1]
                    availIdx += 1

                if maxReach <= coveredUntil:
                    return -1

                selectedCount += 1
                coveredUntil = maxReach

        return selectedCount