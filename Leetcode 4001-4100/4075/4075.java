// Leetcode 4075: Longest Resilient Subarray I
// https://leetcode.com/problems/longest-resilient-subarray-i/
// Solved on 11th of November, 2026
class Solution {
    /**
     * Calculates the length of the longest resilient subarray where removing
     * any single element yields a sum divisible by k.
     *
     * @param nums the input array of integers
     * @param k the divisor used for resilience condition
     * @return the maximum length of a resilient subarray
     */
    public int resilientSubarray(int[] nums, int k) {
        int maxLen = 1;
        int currentLen = 0;
        int currentRem = -1;

        for (int num : nums) {
            int rem = num % k;
            if (rem == currentRem) {
                currentLen++;
            } else {
                if (currentLen > 0) {
                    int step = k / gcd(currentRem, k);
                    int validLen = 1 + ((currentLen - 1) / step) * step;
                    if (validLen > maxLen) {
                        maxLen = validLen;
                    }
                }
                currentRem = rem;
                currentLen = 1;
            }
        }

        if (currentLen > 0) {
            int step = k / gcd(currentRem, k);
            int validLen = 1 + ((currentLen - 1) / step) * step;
            if (validLen > maxLen) {
                maxLen = validLen;
            }
        }

        return maxLen;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}