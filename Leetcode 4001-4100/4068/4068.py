# Leetcode 4068: Maximum Meeting Earnings with Idle Gaps
# https://leetcode.com/problems/maximum-meeting-earnings-with-idle-gaps/
# Solved on 4th of November, 2026
class Solution:
    def maxEarnings(self, meetings: list[list[int]]) -> int:
        """
        Calculates the maximum total earnings achievable from a subset of non-overlapping meetings,
        including idle gap revenues.
        
        Args:
            meetings (list[list[int]]): A 2D list where each inner list represents a meeting 
                                        with [start, end, revenue].
                                        
        Returns:
            int: The maximum total earnings achievable."""
        meetings.sort(key=lambda item: item[1])
        totalMeetings = len(meetings)
        dpValues = [0] * totalMeetings
        maxPrefixValues = [0] * totalMeetings

        def findLastValidMeeting(targetTime: int) -> int:
            leftIndex = 0
            rightIndex = totalMeetings - 1
            bestIndex = -1

            while leftIndex <= rightIndex:
                midIndex = leftIndex + (rightIndex - leftIndex) // 2

                if meetings[midIndex][1] <= targetTime:
                    bestIndex = midIndex
                    leftIndex = midIndex + 1
                else:
                    rightIndex = midIndex - 1

            return bestIndex

        for currentIndex in range(totalMeetings):
            startTime, endTime, revenue = meetings[currentIndex]
            validIndex = findLastValidMeeting(startTime)

            if validIndex != -1:
                dpValues[currentIndex] = max(revenue, maxPrefixValues[validIndex] + startTime + revenue)
            else:
                dpValues[currentIndex] = revenue

            if currentIndex > 0:
                maxPrefixValues[currentIndex] = max(maxPrefixValues[currentIndex - 1], dpValues[currentIndex] - endTime)
            else:
                maxPrefixValues[0] = dpValues[0] - endTime

        return max(dpValues)