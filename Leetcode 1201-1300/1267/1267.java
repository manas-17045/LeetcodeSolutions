// Leetcode 1267: Count Servers that Communicate
// https://leetcode.com/problems/count-servers-that-communicate/
// Solved on 8th of November, 2026
class Solution {
    /**
     * Calculates the total number of servers that can communicate with at least
     * one other server located in the same row or column.
     *
     * @param grid the grid representing the server center where 1 indicates a server and 0 indicates empty space
     * @return the total count of communicating servers
     */
    public int countServers(int[][] grid) {
        int numRows = grid.length;
        int numCols = grid[0].length;
        int[] rowCount = new int[numRows];
        int[] colCount = new int[numCols];

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                if (grid[row][col] == 1) {
                    rowCount[row]++;
                    colCount[col]++;
                }
            }
        }

        int totalCommunicatingServers = 0;

        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                if (grid[row][col] == 1 && (rowCount[row] > 1 || colCount[col] > 1)) {
                    totalCommunicatingServers++;
                }
            }
        }

        return totalCommunicatingServers;
    }
}