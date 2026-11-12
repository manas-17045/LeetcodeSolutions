// Leetcode 3105: Longest Strictly Increasing or Strictly Decreasing Subarray
// https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/
// Solved on 12th of November, 2026
class Solution {
    /**
     * Computes the length of the longest contiguous subarray that is either
     * strictly increasing or strictly decreasing.
     *
     * @param nums the input array of integers
     * @return the maximum length of a strictly increasing or strictly decreasing subarray
     */
    public int longestMonotonicSubarray(int[] nums) {
        int maxLength = 1;
        int increasingLength = 1;
        int decreasingLength = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                increasingLength++;
                decreasingLength = 1;
            } else if (nums[i] < nums[i - 1]) {
                decreasingLength++;
                increasingLength = 1;
            } else {
                increasingLength = 1;
                decreasingLength = 1;
            }

            if (increasingLength > maxLength) {
                maxLength = increasingLength;
            }
            if (decreasingLength > maxLength) {
                maxLength = decreasingLength;
            }
        }

        return maxLength;
    }
}