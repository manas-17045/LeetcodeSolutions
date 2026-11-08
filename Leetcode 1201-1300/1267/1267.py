# Leetcode 1267: Count Servers that Communicate
# https://leetcode.com/problems/count-servers-that-communicate/
# Solved on 8th of November, 2026
class Solution:
    def countServers(self, grid: list[list[int]]) -> int:
        """
        Count the number of servers that can communicate with at least one other server.

        Parameters:
            grid (list[list[int]]): A 2D binary grid where 1 indicates a server and 0 indicates an empty cell.

        Returns:
            int: The total count of servers sharing a row or column with at least one other server.
        """
        numRows = len(grid)
        numCols = len(grid[0])
        rowCount = [0] * numRows
        colCount = [0] * numCols

        for rowIdx in range(numRows):
            for colIdx in range(numCols):
                if grid[rowIdx][colIdx] == 1:
                    rowCount[rowIdx] += 1
                    colCount[colIdx] += 1

        communicatingservers = 0
        for rowIdx in range(numRows):
            for colIdx in range(numCols):
                if grid[rowIdx][colIdx] == 1:
                    if rowCount[rowIdx] > 1 or colCount[colIdx] > 1:
                        communicatingservers += 1

        return communicatingservers