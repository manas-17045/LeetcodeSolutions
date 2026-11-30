// Leetcode 4095: Count Frequency Staircase Subarrays II
// https://leetcode.com/problems/count-frequency-staircase-subarrays-ii/
// Solved on 20th of November, 2026
class Solution {
    /**
     * Counts the number of frequency staircase subarrays in the given array.
     * A subarray is a frequency staircase if its k distinct values, ordered by
     * their first appearance, occur exactly 1, 2, ..., k times respectively.
     *
     * @param nums the input array of positive integers
     * @return the total number of frequency staircase subarrays
     */
    public int countStaircase(int[] nums) {
        int n = nums.length;
        int maxVal = 0;
        for (int num : nums) {
            if (num > maxVal) {
                maxVal = num;
            }
        }

        int[] seen = new int[maxVal + 1];
        int[] freq = new int[maxVal + 1];
        int[] rank = new int[maxVal + 1];
        int totalCount = 0;

        for (int i = 0; i < n; i++) {
            int version = i + 1;
            int distinct = 0;
            int mismatches = 0;
            int remaining = n - i;

            for (int j = i; j < n; j++) {
                int val = nums[j];
                if (seen[val] != version) {
                    distinct++;
                    if (distinct * (distinct + 1) / 2 > remaining) {
                        break;
                    }
                    seen[val] = version;
                    rank[val] = distinct;
                    freq[val] = 1;
                    if (distinct > 1) {
                        mismatches++;
                    }
                } else {
                    int nextFreq = ++freq[val];
                    int targetRank = rank[val];
                    if (nextFreq > targetRank) {
                        break;
                    }
                    if (nextFreq == targetRank) {
                        mismatches--;
                    }
                }

                if (mismatches == 0) {
                    totalCount++;
                }
            }
        }

        return totalCount;
    }
}