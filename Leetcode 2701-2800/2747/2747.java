// Leetcode 2747: Count Zero Request Servers
// https://leetcode.com/problems/count-zero-request-servers/
// Solved on 6th of November, 2026
import java.util.Arrays;

class Solution {
    /**
     * Calculates the number of servers that received no requests during the specified
     * time interval for each given query.
     *
     * @param n the total number of servers
     * @param logs the 2D array of request logs containing server IDs and timestamps
     * @param x the length of the time window preceding each query time
     * @param queries the list of end times for each query interval
     * @return an array containing the count of inactive servers for each query
     */
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        int queryCount = queries.length;
        int logCount = logs.length;
        int[][] indexedQueries = new int[queryCount][2];

        for (int i = 0; i < queryCount; i++) {
            indexedQueries[i][0] = queries[i];
            indexedQueries[i][1] = i;
        }

        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));
        Arrays.sort(indexedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[queryCount];
        int[] serverCounts = new int[n + 1];
        int activeServers = 0;
        int leftIndex = 0;
        int rightIndex = 0;

        for (int i = 0; i < queryCount; i++) {
            int queryTime = indexedQueries[i][0];
            int originalIndex = indexedQueries[i][1];
            int windowStart = queryTime - x;

            while (rightIndex < logCount && logs[rightIndex][1] <= queryTime) {
                int serverId = logs[rightIndex][0];
                if (serverCounts[serverId] == 0) {
                    activeServers++;
                }
                serverCounts[serverId]++;
                rightIndex++;
            }

            while (leftIndex < logCount && logs[leftIndex][1] < windowStart) {
                int serverId = logs[leftIndex][0];
                serverCounts[serverId]--;
                if (serverCounts[serverId] == 0) {
                    activeServers--;
                }
                leftIndex++;
            }

            result[originalIndex] = n - activeServers;
        }

        return result;
    }
}