// Leetcode 2567: Minimum Score by Changing Two Elements
// https://leetcode.com/problems/minimum-score-by-changing-two-elements/
// Solved on 19th of November, 2026
class Solution {
    /**
     * Calculates the minimum possible sum of the high and low scores of an integer
     * array after modifying at most two elements.
     *
     * @param nums the input array of integers containing at least three elements
     * @return the minimum achievable score after changing two elements
     */
    public int minimizeSum(int[] nums) {
        int firstMin = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;
        int thirdMin = Integer.MAX_VALUE;
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int thirdMax = Integer.MIN_VALUE;

        for (int num : nums) {
            if (num < firstMin) {
                thirdMin = secondMin;
                secondMin = firstMin;
                firstMin = num;
            } else if (num < secondMin) {
                thirdMin = secondMin;
                secondMin = num;
            } else if (num < thirdMin) {
                thirdMin = num;
            }

            if (num > firstMax) {
                thirdMax = secondMax;
                secondMax = firstMax;
                firstMax = num;
            } else if (num > secondMax) {
                thirdMax = secondMax;
                secondMax = num;
            } else if (num > thirdMax) {
                thirdMax = num;
            }
        }

        int dropTwoSmallest = firstMax - thirdMin;
        int dropTwoLargest = thirdMax - firstMin;
        int dropOneEach = secondMax - secondMin;

        return Math.min(dropTwoSmallest, Math.min(dropTwoLargest, dropOneEach));
    }
}