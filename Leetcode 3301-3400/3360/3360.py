# Leetcode 3360: Stone Removal Game
# https://leetcode.com/problems/stone-removal-game/
# Solved on 26th of November, 2026
class Solution:
    def canAliceWin(self, n: int) -> bool:
        """
        Determine whether Alice wins the stone removal game.

        Args:
            n (int): The initial number of stones in the pile.

        Returns:
            bool: True if Alice wins the game, False otherwise.
        """
        stonesToRemove = 10
        isAliceTurn = True

        while n >= stonesToRemove and stonesToRemove > 0:
            n -= stonesToRemove
            stonesToRemove -= 1
            isAliceTurn = not isAliceTurn

        return not isAliceTurn