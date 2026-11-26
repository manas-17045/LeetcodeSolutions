// Leetcode 3360: Stone Removal Game
// https://leetcode.com/problems/stone-removal-game/
// Solved on 26th of November, 2026
class Solution {
    /**
     * Determines whether Alice wins the stone removal game when players take turns
     * removing a strictly decreasing number of stones starting with 10 on Alice's first turn.
     *
     * @param n the initial number of stones in the pile
     * @return true if Alice makes the last valid move and wins, false otherwise
     */
    public boolean canAliceWin(int n) {
        if (n >= 55) {
            return false;
        }
        int discriminant = 441 - 8 * n;
        int completedTurns = (21 - (int) Math.ceil(Math.sqrt(discriminant))) / 2;
        return (completedTurns & 1) == 1;
    }
}