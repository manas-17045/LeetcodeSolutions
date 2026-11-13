# Leetcode 4077: Minimize Inversions in a Prefix Tree
# https://leetcode.com/problems/minimize-inversions-in-a-prefix-tree/
# Solved on 13th of November, 2026
class Solution:
    def minInversions(self, words: list[str], target: list[int]) -> int:
        """
        Calculates the minimum possible number of inversions in the traversal of a customized prefix tree.
        
        Args:
            words (list[str]): A list of n unique strings composed of lowercase letters from 'a' to 'j'.
            target (list[int]): A permutation array of integers from 0 to n - 1.
            
        Returns:
            int: The minimum possible number of inversions over all valid child orderings.
        """
        lowestBitIdx = [0] * 1024
        for i in range(1, 1024):
            lowestBitIdx[i] = (i & -i).bit_length() - 1

        maxNodes = sum(len(w) for w in words) + 1
        trie = [-1] * (maxNodes * 10)
        cnt = [0] * (maxNodes * 10)
        descCnt = [0] * maxNodes
        cost = [None] * maxNodes
        nodeCnt = 1
        fixedInversions = 0

        for p in range(len(target)):
            w = words[target[p]]
            curr = 0

            for char in w:
                c = ord(char) - 97
                descCnt[curr] += 1

                for otherC in range(10):
                    if otherC != c and cnt[curr * 10 + otherC] > 0:
                        if cost[curr] is None:
                            cost[curr] = [0] * 100
                        cost[curr][c * 10 + otherC] += cnt[curr * 10 + otherC]

                cnt[curr * 10 + c] += 1

                if trie[curr * 10 + c] == -1:
                    trie[curr * 10 + c] = nodeCnt
                    nodeCnt += 1
                curr = trie[curr * 10 + c]

            fixedInversions += descCnt[curr]

        totalInv = fixedInversions

        for u in range(nodeCnt):
            if cost[u] is None:
                continue

            active = []
            for c in range(10):
                if cnt[u * 10 + c] > 0:
                    active.append(c)

            k = len(active)
            if k <= 1:
                continue

            addCost = [[0] * (1 << k) for _ in range(k)]
            for i in range(k):
                cNxt = active[i]
                for m in range(1, 1 << k):
                    prevIdx = lowestBitIdx[m]
                    cPrev = active[prevIdx]
                    addCost[i][m] = addCost[i][m ^ (1 << prevIdx)] + cost[u][cPrev * 10 + cNxt]

            dp = [float('inf')] * (1 << k)
            dp[0] = 0

            for mask in range(1 << k):
                dMask = dp[mask]
                if dMask == float('inf'):
                    continue
                for i in range(k):
                    if not (mask & (1 << i)):
                        nxtMask = mask | (1 << i)
                        cand = dMask + addCost[i][mask]
                        if cand < dp[nxtMask]:
                            dp[nxtMask] = cand

            totalInv += dp[-1]

        return totalInv