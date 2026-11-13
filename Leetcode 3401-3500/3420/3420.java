// Leetcode 3420: Count Non-Decreasing Subarrays After K Operations
// https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations
// Solved on 13th of November, 2026
class Solution {
    /**
     * Counts the total number of contiguous subarrays that can be made non-decreasing
     * by performing at most k single-element increments independently per subarray.
     *
     * @param nums the input array of integers
     * @param k the maximum number of increment operations allowed per subarray
     * @return the count of valid subarrays that can be made non-decreasing
     */
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] blockValues = new int[n];
        int[] blockLengths = new int [n];
        int head = n;
        int tail = n - 1;
        long totalSubarrays = 0;
        long currentCost = 0;
        int right = n - 1;

        for (int left = n - 1; left >= 0; left--) {
            int currentValue = nums[left];
            int mergedLength = 1;

            while (head <= tail && blockValues[head] <= currentValue) {
                currentCost += (long) (currentValue - blockValues[head]) * blockLengths[head];
                mergedLength += blockLengths[head];
                head++;
            }

            head--;
            blockValues[head] = currentValue;
            blockLengths[head] = mergedLength;

            while (currentCost > k) {
                currentCost -= blockValues[tail] - nums[right];
                blockLengths[tail]--;
                if (blockLengths[tail] == 0) {
                    tail--;
                }
                right--;
            }

            totalSubarrays += right - left + 1;
        }

        return totalSubarrays;
    }
}