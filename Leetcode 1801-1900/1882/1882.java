// Leetcode 1882: Process Tasks Using Servers
// https://leetcode.com/problems/process-tasks-using-servers/
// Solved on 7th of November, 2026
import java.util.PriorityQueue;

class Solution {
    /**
     * Assigns each task to an available server based on server weight and index priorities,
     * maintaining chronological event progression and task queue order.
     *
     * @param servers an array representing the weight of each server
     * @param tasks an array representing the execution time of each task in seconds
     * @return an array containing the index of the server assigned to each task
     */
    public int[] assigntasks(int[] servers, int[] tasks) {
        int numServers = servers.length;
        int numTasks = tasks.length;
        int[] result = new int[numTasks];

        PriorityQueue<Integer> freeServers = new PriorityQueue<>(numServers, (serverA, serverB) -> {
            if (servers[serverA] != servers[serverB]) {
                return Integer.compare(servers[serverA], servers[serverB]);
            }
            return Integer.compare(serverA, serverB);
        });

        for (int serverIndex = 0; serverIndex < numServers; serverIndex++) {
            freeServers.offer(serverIndex);
        }

        PriorityQueue<long[]> busyServers = new PriorityQueue<>(numServers, (entryA, entryB) -> {
            return Long.compare(entryA[0], entryB[0]);
        });

        long currentTime = 0;

        for (int taskIndex = 0; taskIndex < numTasks; taskIndex++) {
            currentTime = Math.max(currentTime, (long) taskIndex);

            while (!busyServers.isEmpty() && busyServers.peek()[0] <= currentTime) {
                freeServers.offer((int) busyServers.poll()[1]);
            }

            if (freeServers.isEmpty()) {
                currentTime = busyServers.peek()[0];
                while (!busyServers.isEmpty() && busyServers.peek()[0] <= currentTime) {
                    freeServers.offer((int) busyServers.poll()[1]);
                }
            }

            int bestServer = freeServers.poll();
            result[taskIndex] = bestServer;
            busyServers.offer(new long[]{currentTime + tasks[taskIndex], bestServer});
        }

        return result;
    }
}