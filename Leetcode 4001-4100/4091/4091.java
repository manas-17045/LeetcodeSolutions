// Leetcode 4091: Count Magical Substring Pairs II
// https://leetcode.com/problems/count-magical-substring-pairs-ii/ 
// Solved on 26th of November, 2026
class Solution {
    /**
     * Counts the number of magical substring pairs (s1, s2) in the given string,
     * where s1 = s[i..j] and s2 = s[j + 1..k] for 0 <= i <= j < k < n, and both
     * substrings contain the exact same number of distinct characters.
     *
     * @param s the input string consisting of lowercase English letters
     * @return the total number of valid index triplets (i, j, k) forming magical pairs
     */
    public long countMagicalPairs(String s) {
        int n = s.length();
        int[] lastOcc = new int[26];
        int[] nextOcc = new int[26];
        int[] leftOrder = new int[26];
        int[] rightOrder = new int[26];
        int leftCount = 0;
        int rightCount = 0;

        for (int i = 0; i < 26; i++) {
            lastOcc[i] = -1;
            nextOcc[i] = n;
        }

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            if (nextOcc[ch] == n) {
                nextOcc[ch] = i;
                rightOrder[rightCount++] = ch;
            }
        }

        long totalPairs = 0;

        for (int j = 0; j < n - 1; j++) {
            int ch = s.charAt(j) - 'a';

            int leftIdx = -1;
            for (int i = 0; i < leftCount; i++) {
                if (leftOrder[i] == ch) {
                    leftIdx = i;
                    break;
                }
            }

            if (leftIdx == -1) {
                leftIdx = leftCount++;
            }
            for (int i = leftIdx; i > 0; i--) {
                leftOrder[i] = leftOrder[i - 1];
            }
            leftOrder[0] = ch;
            lastOcc[ch] = j;

            int nextPos = j + 1;
            while (nextPos < n && s.charAt(nextPos) - 'a' != ch) {
                nextPos++;
            }
            nextOcc[ch] = nextPos;

            if (nextPos == n) {
                rightCount--;
                for (int i = 0; i < rightCount; i++) {
                    rightOrder[i] = rightOrder[i + 1];
                }
            } else {
                int rightIdx = 0;
                while (rightIdx + 1 < rightCount && nextOcc[rightOrder[rightIdx + 1]] < nextPos) {
                    rightOrder[rightIdx] = rightOrder[rightIdx + 1];
                    rightIdx++;
                }
                rightOrder[rightIdx] = ch;
            }

            int maxDistinct = Math.min(leftCount, rightCount);
            for (int d = 0; d < maxDistinct; d++) {
                int leftHigh = lastOcc[leftOrder[d]];
                int leftLow = (d + 1 < leftCount) ? lastOcc[leftOrder[d + 1]] : -1;
                int rightLow = nextOcc[rightOrder[d]];
                int rightHigh = (d + 1 < rightCount) ? nextOcc[rightOrder[d + 1]] : n;

                totalPairs += (long) (leftHigh - leftLow) * (rightHigh - rightLow);
            }
        }

        return totalPairs;
    }
}