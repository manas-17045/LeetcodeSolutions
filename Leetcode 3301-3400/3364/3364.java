// Leetcode 3364: Minimum Positive Sum Subarray
// https://leetcode.com./problems/minimum-positive-sum-subarray/
// Solved on 14th of November, 2026
import java.util.TreeMap;

class Solution {
    /**
     * Finds the minimum positive sum among all contiguous subarrays whose length
     * lies within the inclusive range [l, r].
     *
     * @param nums the list of integers to search
     * @param l the minimum allowed subarray length
     * @param r the maximum allowed subarray length
     * @return the smallest positive sum of a valid subarray, or -1 if none exists
     */
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int length = nums.size();
        int minSum = Integer.MAX_VALUE;
        int endPrefix = 0;
        for (int index = 0; index < l; index++) {
            endPrefix += nums.get(index);
        }

        int addPrefix = 0;
        int removePrefix = 0;
        TreeMap<Integer, Integer> windowCounts = new TreeMap<>();

        for (int index = l; index <= length; index++) {
            windowCounts.merge(addPrefix, 1, Integer::sum);

            if (index > r) {
                int removeCount = windowCounts.get(removePrefix);
                if (removeCount == 1) {
                    windowCounts.remove(removePrefix);
                } else {
                    windowCounts.put(removePrefix, removeCount - 1);
                }
                removePrefix += nums.get(index - r - 1);
            }

            Integer closestPrefix = windowCounts.lowerKey(endPrefix);
            if (closestPrefix != null) {
                minSum = Math.min(minSum, endPrefix - closestPrefix);
            }

            if (index < length) {
                endPrefix += nums.get(index);
                addPrefix += nums.get(index - l);
            }
        }

        return minSum == Integer.MAX_VALUE ? -1 : minSum;
    }
}