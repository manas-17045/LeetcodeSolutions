// Leetcode 4083: Minimum Deletions to Make Array Sharp
// https://leetcode.com/problems/minimum-deletions-to-make-array-sharp/
// Solved on 18th of November, 2026
class Solution {
    /**
     * Calculates the minimum number of deletions needed to make the array sharp,
     * ensuring every pair of adjacent remaining elements has a non-zero bitwise XOR.
     *
     * @param nums the input array of integers
     * @return the minimum number of deletions required so no two adjacent elements are equal
     */
    public int minDeletions(int[] nums) {
        int deletions = 0;
        for (int index = 1; index < nums.length; index++) {
            if ((nums[index] ^ nums[index - 1]) == 0) {
                deletions++;
            }
        }
        return deletions;
    }
}