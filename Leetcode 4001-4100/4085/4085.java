// Leetcode 4085: Find Root of a Colored Tree
// https://leetcode.com/problems/find-root-of-a-colored-tree/
// Solved on 21st of November, 2026
class Solution {
    /**
     * Finds a valid root node for the given undirected colored tree such that orienting
     * all edges away from the root produces a binary tree whose depths strictly follow
     * the cyclic color progression R -> B -> W -> R.
     *
     * @param edges  a 2D array of undirected tree edges connecting pairs of nodes
     * @param colors a string denoting the color ('R', 'B', or 'W') of each node
     * @return the index of a valid root node, or -1 if no such root exists
     */
    public int findColoredRoot(int[][] edges, String colors) {
        int nodeCount = colors.length();
        int[] inDegree = new int[nodeCount];
        int[] degree = new int[nodeCount];

        for (int[] edge : edges) {
            int firstNode = edge[0];
            int secondNode = edge[1];

            char firstChar = colors.charAt(firstNode);
            int firstColor = firstChar == 'R' ? 0 : (firstChar == 'B' ? 1 : 2);

            char secondChar = colors.charAt(secondNode);
            int secondColor = secondChar == 'R' ? 0 : (secondChar == 'B' ? 1 : 2);

            if (firstColor == secondColor) {
                return -1;
            }

            if ((firstColor + 1) % 3 == secondColor) {
                inDegree[secondNode]++;
            } else {
                inDegree[firstNode]++;
            }

            degree[firstNode]++;
            degree[secondNode]++;
        }

        int candidateRoot = -1;
        for (int nodeIndex = 0; nodeIndex < nodeCount; nodeIndex++) {
            if (inDegree[nodeIndex] > 1) {
                return -1;
            }
            if (inDegree[nodeIndex] == 0) {
                if (candidateRoot != -1 || degree[nodeIndex] > 2) {
                    return -1;
                }
                candidateRoot = nodeIndex;
            }
        }

        return candidateRoot;
    }
}