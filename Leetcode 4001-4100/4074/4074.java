// Leetcode 4074: Maximum Product Pair With Target Sum
// https://leetcode.com/problems/maximum-product-pair-with-target-sum/
// Solved on 10th of November, 2026
import java.util.HashMap;
import java.util.Map;

class Solution {
    /**
     * Calculates the minimum total cost to reach step n from step 0.
     *
     * @param n the target step number to reach
     * @param costs a 1-indexed array where costs[i - 1] is the cost of step i
     * @return the minimum total cost to reach step n
     */
    public int[] maxProductPair(int[] nums, int target) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();
        long maxProduct = Long.MIN_VALUE;
        int[] result = new int[]{-1, -1};

        for (int currentIndex = 0; currentIndex < nums.length; currentIndex++) {
            int currentValue = nums[currentIndex];
            int complement = target - currentValue;

            if (currentValue != complement && valueToIndex.containsKey(complement)) {
                long currentProduct = (long) currentValue * complement;
                if (currentProduct > maxProduct) {
                    maxProduct = currentProduct;
                    int complementIndex = valueToIndex.get(complement);
                    if (currentValue > complement) {
                        result[0] = currentIndex;
                        result[1] = complementIndex;
                    } else {
                        result[0] = complementIndex;
                        result[1] = currentIndex;
                    }
                }
            }

            valueToIndex.put(currentValue, currentIndex);
        }

        return result;
    }
}