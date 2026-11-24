// Leetcode 3411: Maximum Subarray With Equal Products
// https://leetcode.com/problems/maximum-subarray-with-equal-products/
// Solved on 24th of November, 2026
class Solution {
    /**
     * Finds the length of the longest contiguous subarray whose element product
     * equals the product of its greatest common divisor and least common multiple.
     *
     * @param nums the input array of positive integers
     * @return the maximum length of a product-equivalent subarray
     */
    public int maxLength(int[] nums) {
        int maxLength = 2;
        int left = 0;
        long windowProduct = 1L;

        for (int right = 0; right < nums.length; right++) {
            while (computeGcd(windowProduct, nums[right]) > 1L) {
                windowProduct /= nums[left];
                left++;
            }
            windowProduct *= nums[right];
            int currentLength = right - left + 1;
            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        return maxLength;
    }

    private long computeGcd(long firstValue, long secondValue) {
        while (secondValue != 0L) {
            long remainder = firstValue % secondValue;
            firstValue = secondValue;
            secondValue = remainder;
        }
        return firstValue;
    }
}