// Leetcode 4066: Maximum Equal Adjacent Pairs After at Most One Replacement
// https://leetcode.com/problems/maximum-equal-adjacent-pairs-after-at-most-one-replacement/
// Solved on 2nd of November, 2026
import java,util.Hashmap;
import java,util.Map;

class Solution {
    /**
     * Calculates the maximum possible number of equal adjacent pairs in the array
     * after replacing all occurrences of at most one value with another distinct value.
     *
     * @param nums the integer array
     * @return the maximum number of equal adjacent pairs achievable
     */
    public int maxEqualAdjacentPairs(int[] nums) {
        int equalCount = 0;
        int maxPairCount = 0;
        Map<Long, Integer> pairFrequencies = new HashMap<>();

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                equalCount++;
            } else {
                long firstValue = Math.min(nums[i], nums[i + 1]);
                long secondValue = Math.max(nums[i], nums[i + 1]);
                long pairKey = (firstValue << 32) | secondValue;
                int frequency = pairFrequencies.merge(pairKey, 1, Integer::sum);
                if (frequency > maxPairCount) {
                    maxPairCount = frequency;
                }
            }
        }

        return equalCount + maxPairCount;
    }
}