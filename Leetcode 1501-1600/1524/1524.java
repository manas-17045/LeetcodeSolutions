// Leetcode 1524: Number of Sub-arrays With Odd Sum
// https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/
// Solved on 15th of November, 2026
class Solution {
    /**
     * Counts the total number of contiguous subarrays whose elements sum to an odd integer.
     *
     * @param arr the input array of integers
     * @return the number of subarrays with an odd sum modulo 10^9 + 7
     */
    public int numOfSubarrays(int[] arr) {
        int mod = 1_000_000_007;
        int evenCount = 1;
        int oddCount = 0;
        int prefixParity = 0;
        int result = 0;

        for (int num : arr) {
            prefixParity ^= (num & 1);
            if (prefixParity == 1) {
                result = (result + evenCount) % mod;
                oddCount++;
            } else {
                result = (result + oddCount) % mod;
                evenCount++;
            }
        }

        return result;
    }
}