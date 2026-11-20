// Leetcode 3041: Maximize Consecutive Elements in an Array After Modification
// https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/
// Solved on 20th of November, 2026
import java.util.Arrays;

class Solution {
    /**
     * Computes the maximum number of consecutive elements that can be selected
     * after optionally increasing any element in the array by at most one.
     *
     * @param nums the input array of positive integers
     * @return the maximum length of a consecutive sequence that can be formed
     */
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int maxLength = 1;
        int dpCurrent = 1;
        int dpNext = 1;

        for (int i = 1; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];
            if (diff == 0) {
                dpNext = dpCurrent + 1;
            } else if (diff == 1) {
                int nextLength = dpNext + 1;
                int currentLength = dpCurrent + 1;
                dpCurrent = currentLength;
                dpNext = nextLength;
            } else if (diff == 2) {
                dpCurrent = dpNext + 1;
                dpNext = 1;
            } else {
                dpCurrent = 1;
                dpNext = 1;
            }
            maxLength = Math.max(maxLength, Math.max(dpCurrent, dpNext));
        }

        return maxLength;
    }
}