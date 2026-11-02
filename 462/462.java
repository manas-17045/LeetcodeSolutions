// Leetcode 462: Minimum Moves to Equal Array Elements II
// https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/
// Solved on 2nd of November, 2026
class Solution {
    /**
     * Calculates the minimum number of moves required to make all array elements equal.
     *
     * @param nums the array of integers to make equal
     * @return the minimum number of increment or decrement moves required
     */
    public int minMoves2(int[] nums) {
        int targetIndex = nums.length / 2;
        int median = findKthElement(nums, targetIndex);
        int totalMoves = 0;
        for (int num : nums) {
            totalMoves += Math.abs(num - median);
        }
        return totalMoves;
    }

    private int findKthElement(int[] nums, int targetIndex) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int randomIndex = left + (int) ((right - left + 1) * Math.random());
            int pivotValue = nums[randomIndex];
            int lessThan = left;
            int greaterThan = right;
            int currentIndex = left;
            while (currentIndex <= greaterThan) {
                if (nums[currentIndex] < pivotValue) {
                    swap(nums, lessThan, currentIndex);
                    lessThan++;
                    currentIndex++;
                } else if (nums[currentIndex] > pivotValue) {
                    swap(nums, currentIndex, greaterThan);
                    greaterThan--;
                } else {
                    currentIndex++;
                }
            }
            if (targetIndex >= lessThan && targetIndex <= greaterThan) {
                return nums[targetIndex];
            } else if (targetIndex < lessThan) {
                right = lessThan - 1;
            } else {
                left = greaterThan + 1;
            }
        }
        return nums[targetIndex];
    }

    private void swap(int[] nums, int firstIndex, int secondIndex) {
        int temporary = nums[firstIndex];
        nums[firstIndex] = nums[secondIndex];
        nums[secondIndex] = temporary;
    }
}