# Leetcode 4092: Binary Digit Score
# https://leetcode.com/problems/binary-digit-score/
# Solved on 27th of November, 2026
class Solution:
    def calculateScore(self, a: int, b: int) -> int:
        """
        Calculate the binary digit score based on the set bit counts of two integers.

        Args:
            a (int): The first positive integer.
            b (int): The second positive integer.

        Returns:
            int: The product of set bit counts if the first count is greater than or equal to the second, otherwise the integer division of the second count by the first.
        """
        firstSetBits = a.bit_count()
        secondSetBits = b.bit_count()

        if firstSetBits >= secondSetBits:
            return firstSetBits * secondSetBits

        return secondSetBits // firstSetBits