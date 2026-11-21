# Leetcode 4085: Find Root of a Colored Tree
# https://leetcode.com/problems/find-root-of-a-colored-tree/
# Solved on 21st of November, 2026
class Solution:
    def findColoredRoot(self, edges: list[list[int]], colors: str) -> int:
        """
        Finds a valid root node for an undirected tree such that orienting all
        edges away from the root gives each node at most two children and forms
        the repeating depth-wise color cycle R -> B -> W -> R.

        Args:
            edges (list[list[int]]): List of undirected edges [u, v] forming a tree.
            colors (str): String of length n representing each node's color ('R', 'B', or 'W').

        Returns:
            int: Index of a valid root node satisfying both conditions, or -1 if none exists.
        """
        nodeCount = len(colors)
        colorMap = {'R': 0, 'B': 1, 'W': 2}
        inDegree = [0] * nodeCount
        outDegree = [0] * nodeCount

        for firstNode, secondNode in edges:
            firstColor = colorMap[colors[firstNode]]
            secondColor = colorMap[colors[secondNode]]

            if (firstColor + 1)% 3 == secondColor:
                outDegree[firstNode] += 1
                inDegree[secondNode] += 1
            elif (secondColor + 1) % 3 == firstColor:
                outDegree[secondNode] += 1
                inDegree[firstNode] += 1
            else:
                return -1

        candidateRoot = -1
        for nodeIndex in range(nodeCount):
            if outDegree[nodeIndex] > 2:
                return -1

            if inDegree[nodeIndex] == 0:
                if candidateRoot != -1:
                    return -1
                candidateRoot = nodeIndex
            elif inDegree[nodeIndex] != 1:
                return -1

        return candidateRoot