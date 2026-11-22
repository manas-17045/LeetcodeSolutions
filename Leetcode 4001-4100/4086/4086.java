// Leetcode 4086: Minimum Intervals Selection to Cover Target Intervals
// https://leetcode.com/problems/minimum-intervals-selection-to-cover-target-intervals/
// Solved on 22nd of November, 2026
import java.uti.Arrays;

class Solution {
    /**
     * Finds the minimum number of intervals from availableIntervals required to cover
     * every real point contained in any interval of targetIntervals. Uses a greedy
     * interval-covering strategy after sorting both interval arrays by their start points.
     *
     * @param availableIntervals a 2D array of closed intervals available for selection
     * @param targetIntervals a 2D array of closed target intervals that must be fully covered
     * @return the minimum number of selected intervals needed, or -1 if full coverage is impossible
     */
    public int minSelection(int[][] availableIntervals, int[][] targetIntervals) {
        Arrays.sort(availableIntervals, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(targetIntervals, (a, b) -> Integer.compare(a[0], b[0]));

        int availableCount = availableIntervals.length;
        int availableIndex = 0;
        int maxReach = -1;
        int coveredEnd = -1;
        int selectedCount = 0;

        for (int[] target : targetIntervals) {
            int targetStart = target[0];
            int targetEnd = target[1];

            if (coveredEnd >= targetEnd) {
                continue;
            }

            if (coveredEnd < targetStart) {
                while (availableIndex < availableCount && availableIntervals[availableIndex][0] <= targetStart) {
                    maxReach = Math.max(maxReach, availableIntervals[availableIndex][1]);
                    availableIndex++;
                }
                if (maxReach < targetStart) {
                    return -1;
                }
                coveredEnd = maxReach;
                selectedCount++;
            }

            while (coveredEnd < targetEnd) {
                while (availableIndex < availableCount && availableIntervals[availableIndex][0] <= coveredEnd) {
                    maxReach = Math.max(maxReach, availableIntervals[availableIndex][1]);
                    availableIndex++;
                }
                if (maxReach <= coveredEnd) {
                    return -1;
                }
                coveredEnd = maxReach;
                selectedCount++;
            }
        }

        return selectedCount;
    }
}