// Leetcode 2243: Calculate Digit Sum of a String
// https://leetcode.com/problems/calculate-digit-sum-of-a-strinng/
// Solved on 16th of November, 2026
class Solution {
    /**
     * Repeatedly partitions a numeric string into consecutive groups of size k,
     * replaces each group with the sum of its digits, and concatenates the sums
     * until the resulting string length is less than or equal to k.
     *
     * @param s the input string consisting solely of digit characters
     * @param k the maximum group size per round and target length threshold
     * @return the final string after all digit-sum reduction rounds complete
     */
    public String digitSum(String s, int k) {
        StringBuilder roundBuilder = new StringBuilder(s.length());
        while (s.length() > k) {
            roundBuilder.setLength(0);
            for (int startIndex = 0; startIndex < s.length(); startIndex += k) {
                int groupSum = 0;
                int groupEnd = Math.min(startIndex + k, s.length());
                for (int index = startIndex; index < groupEnd; index++) {
                    groupSum += s.charAt(index) - '0';
                }
                roundBuilder.append(groupSum);
            }
            s = roundBuilder.toString();
        }
        return s;
    }
}