// Leetcode 4068: Maximize Meeting Earnings with Idle Gaps
// https://leetcode.com/problems/maximize-meeting-earnings-with-idle-gaps/
// Solved on 4th of November, 2026
import java.util.Arrays;

class Solution {
    /**
     * Calculates the maximum total earnings achievable by selecting a non-overlapping subset of meetings.
     *
     * @param meetings A 2D integer array where each element represents a meeting's start time, end time, and revenue.
     * @return The maximum total earnings achievable.
     */
    public long maxEarnings(int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));
        int count = meetings.length;
        long[] earnings = new long[count];
        long[] maxPrefix = new long[count];
        long maxTotalEarnings = 0;

        for (int i = 0; i < count; i++) {
            int start = meetings[i][0];
            int end = meetings[i][1];
            int revenue = meetings[i][2];
            earnings[i] = revenue;
            int left = 0;
            int right = i - 1;
            int bestIdx = -1;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (meetings[mid][1] <= start) {
                    bestIdx = mid;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            if (bestIdx != -1) {
                long combinedEarnings = maxPrefix[bestIdx] + start + revenue;
                if (combinedEarnings > earnings[i]) {
                    earnings[i] = combinedEarnings;
                }
            }

            if (earnings[i] > maxTotalEarnings) {
                maxTotalEarnings = earnings[i];
            }

            long currentVal = earnings[i] - end;

            if (i == 0) [
                maxPrefix[i] = currentVal;
            ] else {
                maxPrefix[i] = Math.max(maxPrefix[i - 1], currentVal);
            }
        }

        return maxTotalEarnings;
    }
}