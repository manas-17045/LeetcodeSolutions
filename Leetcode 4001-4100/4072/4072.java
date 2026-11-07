// Leetcode 4072: Maximum Alternating Subarray Sum With One Deletion
// https://leetcode.com/problems/maximum-alternating-subarray-sum-with-one-deletion/
// Solved on 7th of November, 2026
class Solution {
    /**
     * Calculates the maximum possible alternating sum of a chosen subarray
     * from the given array after deleting at most one element.
     *
     * @param nums the input array of integers
     * @return the maximum alternating subarray sum achievable
     */
    public long maxAlternatingSum(int[] nums) {
        long negInf = -1_000_000_000_000_000L;
        long dp0Odd = negInf;
        long dp0Even = negInf;
        long dp1Odd = negInf;
        long dp1Even = negInf;
        long maxSum = negInf;

        for (int num : nums) {
            long current = num;

            long nextDp0Odd = Math.max(current, dp0Even + current);
            long nextDp0Even = dp0Odd - current;

            long nextDp1Odd = Math.max(dp0Odd, dp1Even + current);
            long nextDp1Even = Math.max(dp0Even, dp1Odd - current);

            maxSum = Math.max(maxSum, nextDp0Odd);
            maxSum = Math.max(maxSum, nextDp0Even);
            maxSum = Math.max(maxSum, nextDp1Odd);
            maxSum = Math.max(maxSum, nextDp1Even);

            dp0Odd = nextDp0Odd;
            dp0Even = nextDp0Even;
            dp1Odd = nextDp1Odd;
            dp1Even = nextDp1Even;
        }

        return maxSum;
    }
}