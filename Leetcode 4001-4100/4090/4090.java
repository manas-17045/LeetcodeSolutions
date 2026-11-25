// Leetcode 4090: Count Magical Substring Pairs I
// https://leetcode.com/problems/count-magical-substring-pairs-i/
// Solved on 25th of November, 2026
class Solution {
    /**
     * Counts the number of index triplets (i, j, k) with 0 <= i <= j < k < n
     * such that the substrings s[i..j] and s[j + 1..k] contain the exact same
     * number of distinct characters.
     *
     * @param s the input string consisting of lowercase English letters
     * @return the total number of magical substring pairs
     */
    public int countMagicalPairs(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        int[] firstPos = new int[26];
        int[] leftOrder = new int[26];
        int[] rightOrder = new int[26];

        for (int i = 0; i < 26; i++) {
            lastPos[i] = -1;
            firstPos[i] = n;
        }

        int rightCount = 0;
        for (int i = 0; i < n; i++) {
            int charIndex = s.charAt(i) - 'a';
            if (firstPos[charIndex] == n) {
                firstPos[charIndex] = i;
                rightOrder[rightCount++] = charIndex;
            }
        }

        int leftCount = 0;
        int totalPairs = 0;

        for (int j = 0; j < n - 1; j++) {
            char currentChar = s.charAt(j);
            int charIndex = currentChar - 'a';

            int leftPos = -1;
            for (int i = 0; i < leftCount; i++) {
                if (leftOrder[i] == charIndex) {
                    leftPos = i;
                    break;
                }
            }
            if (leftPos == -1) {
                leftPos = leftCount++;
            }
            for (int i = leftPos; i > 0; i--) {
                leftOrder[i] = leftOrder[i - 1];
            }
            leftOrder[0] = charIndex;
            lastPos[charIndex] = j;

            int nextIndex = j + 1;
            while (nextIndex < n && s.charAt(nextIndex) != currentChar) {
                nextIndex++;
            }
            firstPos[charIndex] = nextIndex;

            int rightPos = 0;
            while (rightPos + 1 < rightCount && firstPos[rightOrder[rightPos + 1]] < nextIndex) {
                rightOrder[rightPos] = rightOrder[rightPos + 1];
                rightPos++;
            }
            if (nextIndex == n) {
                rightCount--;
            } else {
                rightOrder[rightPos] = charIndex;
            }

            int maxDistinct = Math.min(leftCount, rightCount);
            for (int d = 0; d < maxDistinct; d++) {
                int currentLeft = lastPos[leftOrder[d]];
                int prevLeft = (d + 1 < leftCount) ? lastPos[leftOrder[d + 1]] : -1;
                int leftWays = currentLeft - prevLeft;

                int currentRight = firstPos[rightOrder[d]];
                int nextRight = (d + 1 < rightCount) ? firstPos[rightOrder[d + 1]] : n;
                int rightWays = nextRight - currentRight;

                totalPairs += leftWays * rightWays;
            }
        }

        return totalPairs;
    }
}