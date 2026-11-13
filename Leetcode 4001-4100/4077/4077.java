// Leetcode 4077: Minimize Inversions in a Prefix Tree
// https://leetcode.com/problems/minimize-inversions-in-a-prefix-tree/
// Solved on 13th of November, 2026
class Solution {
    /**
     * Calculates the minimum possible number of inversions generated during a pre-order 
     * traversal of a prefix tree formed by a given array of words, allowing independent 
     * reordering of child branches at each node.
     * 
     * @param words  An array of unique strings containing lowercase English letters ('a' to 'j').
     * @param target An array of integers representing the desired relative order of indices.
     * @return The minimum possible number of inversions over all choices of child orderings.
     */
    public int minInversions(String[] words, int[] target) {
        int maxNodes = 1;
        for (int i = 0; i < words.length; i++) {
            maxNodes += words[i].length();
        }

        int[][] trie = new int[maxNodes][10];
        int[] markedIndex = new int[maxNodes];
        for (int i = 0; i < maxNodes; i++) {
            markedIndex[i] = -1;
        }

        int[][] cost = new int[maxNodes][100];
        int[][] childCount = new int[maxNodes][10];
        int[] descendantCount = new int[maxNodes];
        int nodeCount = 1;

        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];
            int curr = 0;
            for (int j = 0; j < currentWord.length(); j++) {
                int charIndex = currentWord.charAt(j) - 'a';
                if (trie[curr][charIndex] == 0) {
                    trie[curr][charIndex] = nodeCount++;
                }
                curr = trie[curr][charIndex];
            }
            markedIndex[curr] = i;
        }

        int totalInversions = 0;

        for (int i = 0; i < target.length; i++) {
            int wordIdx = target[i];
            String currentWord = words[wordIdx];
            int curr = 0;

            for (int j = 0; j < currentWord.length(); j++) {
                int charIndex = currentWord.charAt(j) - 'a';

                for (int prevChar = 0; prevChar < 10; prevChar++) {
                    if (prevChar != charIndex && childCount[curr][prevChar] > 0) {
                        cost[curr][charIndex * 10 + prevChar] += childCount[curr][prevChar];
                    }
                }

                childCount[curr][charIndex]++;
                descendantCount[curr]++;
                curr = trie[curr][charIndex];

                if (markedIndex[curr] == wordIdx) {
                    totalInversions += descendantCount[curr];
                }
            }
        }

        int[] dp = new int[1024];

        for (int u = 0; u < nodeCount; u++) {
            int activeMask = 0;
            for (int i = 0; i < 10; i++) {
                if (trie[u][i] != 0) {
                    activeMask |= (1 << i);
                }
            }

            if (activeMask == 0 || (activeMask & (activeMask - 1)) == 0) {
                continue;
            }

            for (int mask = 0; mask <= activeMask; mask++) {
                if ((mask | activeMask) == activeMask) {
                    dp[mask] = 1000000000;
                }
            }
            dp[0] = 0;

            for (int mask = 0; mask <= activeMask; mask++) {
                if ((mask | activeMask) != activeMask) {
                    continue;
                }
                if (dp[mask] == 1000000000) {
                    continue;
                }

                for (int nxt = 0; nxt < 10; nxt++) {
                    if ((activeMask & (1 << nxt)) != 0 && (mask & (1 << nxt)) == 0) {
                        int sumCost = 0;
                        for (int prev = 0; prev < 10; prev++) {
                            if ((mask & (1 << prev)) != 0) {
                                sumCost += cost[u][prev * 10 + nxt];
                            }
                        }
                        int nextMask = mask | (1 << nxt);
                        if (dp[mask] + sumCost < dp[nextMask]) {
                            dp[nextMask] = dp[mask] + sumCost;
                        }
                    }
                }
            }
            totalInversions += dp[activeMask];
        }

        return totalInversions;
    }
}