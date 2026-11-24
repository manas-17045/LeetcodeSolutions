// Leetcode 4089: Count Subarrays With Loose Bounds
// https://leetcode.com/problems/count-subarrays-with-loose-bounds/
// Solved on 24th of November, 2026
class Solution {
    /**
     * Counts the total number of contiguous subarrays in which every element
     * lies within the inclusive range defined by minK and maxK.
     *
     * @param nums the input array of integers
     * @param minK the minimum allowed element value in a valid subarray
     * @param maxK the maximum allowed element value in a valid subarray
     * @return the total count of loose-bound subarrays
     */
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long totalSubarrays = 0;
        long currentStreak = 0;
        for (num : nums) {
            if (num >= minK && num <= maxK) {
                currentStreak++;
                totalSubarrays += currentStreak;
            } else {
                currentStreak = 0;
            }
        }
        return totalSubarrays;
    }
}