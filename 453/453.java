// Leetcode 453: Minimum Moves to Equal Array Elements
// https://leetcode.com/problems/minimum-moves-to-equal-array-elements/
// Solved on 1st of November, 2026
class Solution {
    /**
     * Computes the minimum number of moves to make all array elements equal
     * by incrementing n - 1 elements by 1 in each move.
     *
     * @param nums the input array of integers
     * @return the minimum number of moves required
     */
    public int minMoves(int[] nums) {
        int minVal = nums[0];
        for (int num : nums) {
            if (num < minVal) {
                minVal = num;
            }
        }
        int totalMoves = 0;
        for (int num : nums) {
            totalMoves += num - minVal;
        }
        return totalMoves;
    }
}