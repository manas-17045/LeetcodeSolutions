// Leetcode 4084: Last Visited Cell in a Directional Grid
// https://leetcode.com/problems/last-visited-cell-in-a-directional-grid/
// Solved on 19th of November, 2026
class Solution {
    /**
     * Finds the final cell reached in a directional grid before stepping out of bounds
     * or revisiting a previously visited cell, starting from the top-left corner.
     *
     * @param grid the 2D character matrix containing movement directions ('L', 'R', 'U', 'D')
     * @return a two-element integer array containing the 0-based row and column indices of the last visited cell
     */
    public int[] lastVisitedCell(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int row = 0;
        int col = 0;

        while (true) {
            char direction = grid[row][col];
            grid[row][col] = '#';

            int nextRow = row;
            int nextCol = col;

            if (direction == 'L') {
                nextCol--;
            } else if (direction == 'R') {
                nextCol++;
            } else if (direction == 'U') {
                nextRow--;
            } else if (direction == 'D') {
                nextRow++;
            }

            if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols || grid[nextRow][nextCol] == '#') {
                return new int[]{row, col};
            }

            row = nextRow;
            col = nextCol;
        }
    }
}