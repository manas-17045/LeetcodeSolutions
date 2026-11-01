// Leetcode 4065: Rearrange Array by Removing Distinct Values
// https://leetcode.com/problems/rearrange-arrayby-removing-distinct-values/
// Solved on 1st of November, 2026
class Solution {
    /**
     * Rearranges the array by repeatedly identifying all distinct values,
     * removing one occurrence of each in ascending order, and appending
     * them to the result until all elements are processed.
     *
     * @param nums the input array of integers to be rearranged
     * @return the rearranged array following the distinct values removal process
     */
    public int[] rearrangeArray(int[] nums) {
        int[] frequency = new int[101];
        int minValue = nums[0];
        int maxValue = nums[0];

        for (int num : nums) {
            frequency[num]++;
            if (num < minValue) {
                minValue = num;
            } else if (num > maxValue) {
                maxValue = num;
            }
        }

        int[] distinctValues = new int[nums.length];
        int distinctCount = 0;

        for (int value = minValue; value <= maxValue; value++) {
            if (frequency[value] > 0) {
                distinctValues[distinctCount++] = value;
            }
        }

        int[] result = new int[nums.length];
        int resultIndex = 0;

        while (distinctCount > 0) {
            int newCount = 0;
            for (int i = 0; i < distinctCount; i++) {
                int value = distinctValues[i];
                result[resultIndex++] = value;
                frequency[value]--;
                if (frequency[value] > 0) {
                    distinctValues[newCount++] = value;
                }
            }
            distinctCount = newCount;
        }

        return result;
    }
}