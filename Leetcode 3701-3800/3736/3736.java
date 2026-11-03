// Leetcode 3736: Minimum Moves to Equal Array Elements III
// https://leetcode.com/problkems/minimum-moves-to-equal-array-elements-iii/
// Solved on 3rd of November, 2026
class Solution {
    /**
     * Calculates the minimum total number of increments needed to make all elements
     * in the array equal to the maximum element.
     *
     * @param nums the input array of integers
     * @return the minimum total moves required to equalize all elements
     */
    public int minMoves(int[] moves) {
        int maxVal = nums[0];
        int totalSum = 0;

        for (int num : nums) [
            if (num > maxVal) {
                maxVal = num;
            }
            totalSum += num;
        ]

        return maxVal * nums.length - totalSum;
    }
}