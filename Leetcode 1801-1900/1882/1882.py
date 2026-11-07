# Leetcode 1882: Process Tasks Using Servers
# https://leetcode.com/problems/process-tasks-using-servers/
# Solved on 7th of November, 2026
import heapq


class Solution:
    def assignTasks(self, servers: list[int], tasks: list[int]) -> list[int]:
        """
        Assigns each task in sequence to an available server with minimum weight,
        breaking ties by server index.

        Parameters:
            servers (list[int]): Server weights where servers[i] is the weight of server i.
            tasks (list[int]): Task durations where tasks[j] is the time needed for task j.

        Returns:
            list[int]: Server index assigned to each task in arrival order.
        """
        freeServers = [(servers[serverIndex], serverIndex) for serverIndex in range(len(servers))]
        heapq.heapify(freeServers)
        busyServers = []
        assignedServers = []
        currentTime = 0

        for taskIndex, taskDuration in enumerate(tasks):
            currentTime = max(currentTime, taskIndex)

            if not freeServers:
                currentTime = max(currentTime, busyServers[0][0])

            while busyServers and busyServers[0][0] <= currentTime:
                serverReleaseTime, serverWeight, serverIndex = heapq.heappop(busyServers)
                heapq.heappush(freeServers, (serverWeight, serverIndex))

            serverWeight, serverIndex = heapq.heappop(freeServers)
            assignedServers.append(serverIndex)
            heapq.heappush(busyServers, (currentTime + taskDuration, serverWeight, serverIndex))

        return assignedServers