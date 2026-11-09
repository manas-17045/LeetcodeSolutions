// Leetcode 1606: Find Servers That Handled Most Number of Requests
// https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/
// Solved on 9th of November, 2026
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeSet;

class Solution {
    /**
     * Identifies the server or servers that successfully handled the greatest
     * number of incoming requests based on the arrival and load parameters.
     *
     * @param k the total number of servers available
     * @param arrival the arrival timestamps of requests in strictly increasing order
     * @param load the durations required to process corresponding requests
     * @return a list of server IDs that handled the maximum number of requests
     */
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        int[] requestCounts = new int[k];
        TreeSet<Integer> availableServers = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            availableServers.add(i);
        }

        PriorityQueue<int[]> busyServers = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int maxRequests = 0;
        int numRequests = arrival.length;

        for (int i = 0; i < numRequests; i++) {
            int currentTime = arrival[i];
            int currentLoad = load[i];

            while (!busyServers.isEmpty() && busyServers.peek()[0] <= currentTime) {
                availableServers.add(busyServers.poll()[1]);
            }

            if (availableServers.isEmpty()) {
                continue;
            }

            Integer assignedServer = availableServers.ceiling(i % k);
            if (assignedServer == null) {
                assignedServer = availableServers.first();
            }

            availableServers.remove(assignedServer);
            busyServers.offer(new int[] {currentTime + currentLoad, assignedServer});
            requestCounts[assignedServer]++;
            if (requestCounts[assignedServer] > maxRequests) {
                maxRequests = requestCounts[assignedServer];
            }
        }

        List<Integer> busiest = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (requestCounts[i] == maxRequests) {
                busiest.add(i);
            }
        }

        return busiest;
    }
}