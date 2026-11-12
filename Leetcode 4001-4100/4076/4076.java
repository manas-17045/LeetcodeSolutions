// Leetcode 4076: Longest Resilient Subarray II
// https://leetcode.com/problems/longest-resilient-subarray-ii/
// Solved on 12th of November, 2026
class Solution {
    /**
     * Finds the length of the longest contiguous subarray in which removing any
     * single element leaves the remaining elements with a sum divisible by the
     * given divisor.
     *
     * @param nums the input array of positive integers
     * @param k    the positive integer divisor
     * @return the maximum length of a resilient subarray
     */
    public int resilientSubarray(int[] nums, int k) {
        int maxLength = 1;
        int runLength = 1;
        int currentRemainder = nums[0] % k;

        for (int i = 1; i < nums.length; i++) {
            int nextRemainder = nums[i] % k;
            if (nextRemainder == currentRemainder) {
                runLength++;
            } else {
                int step = k / gcd(currentRemainder, k);
                int candidateLength = 1 + ((runLength - 1) / step) * step;
                if (candidateLength > maxLength) {
                    maxLength = candidateLength;
                }
                currentRemainder = nextRemainder;
                runLength = 1;
            }
        }

        int step = k / gcd(currentRemainder, k);
        int candidateLength = 1 + ((runLength - 1) / step) * step;
        if (candidateLength > maxLength) {
            maxLength = candidateLength;
        }

        return maxLength;
    }

    private int gcd(int firstValue, int secondValue) {
        while (secondValue != 0) {
            int remainder = firstValue % secondValue;
            firstValue = secondValue;
            secondValue = remainder;
        }
        return firstValue;
    }
}