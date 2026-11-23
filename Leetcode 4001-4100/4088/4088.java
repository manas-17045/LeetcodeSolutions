// Leetcode 4088: Difference Between Peaks and Valleys
// https://leetcode.com/problems/difference-between-peaks-and-valleys/
// Solved on 23rd of November, 2026
class Solution {
    /**
     * Calculates the difference between the sum of all peak values and the sum
     * of all valley values in the given integer array. An interior element is
     * a peak if it is strictly greater than both adjacent neighbors, and a
     * valley if it is strictly less than both adjacent neighbors.
     *
     * @param nums the input array of integers
     * @return the sum of all peak values minus the sum of all valley values
     */
    public int peakValleyDifference(int[] nums) {
        int difference = 0;
        int length = nums.length;

        for (int index = 1; index < length - 1; index++) {
            int current = nums[index];
            int left = nums[index - 1];
            int right = nums[index + 1];

            if (current > left && current > right) {
                difference += current;
            } else if (current < left && current < right) {
                difference -= current;
            }
        }

        return difference;
    }
}