// Leetcode 3076: Process Restricted Friend Requests
// https://leetcode.com/problems/process-restricted-friend-requests/
// Solved on 29th of November, 2026
class Solution {
    /**
     * Processes a sequence of friend requests while enforcing pairwise network restrictions
     * using a Disjoint Set Union (Union-Find) data structure with path compression and union by rank.
     *
     * @param n the total number of people in the network, labeled from 0 to n - 1
     * @param restrictions a 2D array where each pair represents two people who cannot become direct or indirect friends
     * @param requests a 2D array where each pair represents a sequential friend request between two people
     * @return a boolean array indicating whether each corresponding friend request succeeds
     */
    public boolean[] firendRequests(int n, int[][] restrctions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int personIndex = 0; personIndex < n; personIndex++) {
            parent[personIndex] = personIndex;
        }

        int requestCount = requests.length;
        boolean[] result = new boolean[requestCount];

        for (int requestIndex = 0; requestIndex < requestCount; requestIndex++) {
            int firstRoot = find(parent, requests[requestIndex][0]);
            int secondRoot = find(parent, requests[requestIndex][1]);

            if (firstRoot == secondRoot) {
                result[requestIndex] = true;
                continue;
            }

            boolean canConnect = true;
            for (int[] restriction : restrictions) {
                int restrictedFirstRoot = find(parent, restriction[0]);
                int restrictedSecondRoot = find(parent, restriction[1]);

                if ((restrictedFirstRoot == firstRoot && restrictedSecondRoot == secondRoot)
                        || (restrictedFirstRoot == secondRoot && restrictedSecondRoot == firstRoot)) {
                    canConnect = false;
                    break;
                }
            }

            if (canConnect) {
                if (rank[firstRoot] < rank[secondRoot]) {
                    parent[firstRoot] = secondRoot;
                } else if (rank[firstRoot] > rank[secondRoot]) {
                    parent[secondRoot] = firstRoot;
                } else {
                    parent[secondRoot] = firstRoot;
                    rank[firstRoot]++;
                }
                result[requestIndex] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int node) {
        if (parent[node] != node) {
            parent[node] = find(parent, parent[node]);
        }
        return parent[node];
    }
}