// Leetcode 4067: Longest Subarray With Restricted Pair Sums
// https://leetcode.com/problems/longest-subarray-with-restricted-pair-sums/
// Solved on 3rd of November, 2026
import java.util.Arrays;

class Solution {
    /**
     * Calculates the maximum length of a valid subarray where no three distinct
     * indices satisfy the condition that the sum of two elements equals the third.
     *
     * @param nums the input array of positive integers
     * @return the maximum length of such a valid subarray
     */
    public int maxSubarray(int[] nums) {
        int n = nums.length;
        int[] maxSmallerSum = new int[1001];
        int[] maxSmallerDiff = new int[1001];
        Arrays.fill(maxSmallerSum, -1);
        Arrays.fill(maxSmallerDiff, -1);

        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            int currentVal = nums[right];
            int forbiddenIndex = Math.max(maxSmallerSum[currentVal], maxSmallerDiff[currentVal]);
            if (forbiddenIndex >= left) {
                left = forbiddenIndex + 1;
            }

            for (int prev = 0; prev < right; prev++) {
                int prevVal = nums[prev];
                int sumVal = prevVal + currentVal;
                if (sumVal <= 1000) {
                    if (prev > maxSmallerSum[sumVal]) {
                        maxSmallerSum[sumVal] = prev;
                    }
                }
                int diffVal = Math.abs(prevVal - currentVal);
                if (prev > maxSmallerDiff[diffVal]) {
                    maxSmallerDiff[diffVal] = prev;
                }
            }

            int currentLength = right - left + 1;
            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        return maxLength;
    }
}