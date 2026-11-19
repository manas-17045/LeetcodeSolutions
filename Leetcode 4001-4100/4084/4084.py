# Leetcode 4084: Last Visited Cell in a Directional Grid
# https://leetcode.com/problems/last-visited-cell-in-a-directional-grid/
# Solved on 19th of November, 2026
class Solution:
    def lastVisitedCell(self, grid: list[list[str]]) -> list[int]:
        """
        Simulates step-by-step traversal across a directional grid until leaving bounds or revisiting a cell.

        Args:
            grid (list[list[str]]): An m x n matrix containing directional characters ('L', 'R', 'U', 'D').

        Returns:
            list[int]: A two-element list [row, col] representing the 0-based indices of the last visited cell.
        """
        rowCount = len(grid)
        colCount = len(grid[0])
        currRow = 0
        currCol = 0

        while True:
            direction = grid[currRow][currCol]
            grid[currRow][currCol] = ""

            if direction == "L":
                nextRow = currRow
                nextCol = currCol - 1
            elif direction == "R":
                nextRow = currRow
                nextCol = currCol + 1
            elif direction == "U":
                nextRow = currRow - 1
                nextCol = currCol
            else:
                nextRow = currRow + 1
                nextCol = currCol

            if nextRow < 0 or nextRow >= rowCount or nextCol < 0 or nextCol >= colCount or grid[nextRow][nextCol] == "":
                break

            currRow = nextRow
            currCol = nextCol

        return [currRow, currCol]