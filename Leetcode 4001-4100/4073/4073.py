# Leetcode 4073: Count Good Strings
# https://leetcode.com/problems/count-good-strings/
# Solved on 8th of November, 2026
class Solution:
    def countGoodStrings(self, n: int) -> int:
        """
        Calculates the number of good strings of a given length.

        Args:
            n (int): The length of the string.

        Returns:
            int: The total number of valid good strings modulo 10^9 + 7.
        """
        modValue = 1000000007
        fibCurrent = 0
        fibNext = 1

        bitLength = n.bit_length()

        for bitIndex in range(bitLength - 1, -1, -1):
            fibDouble = (fibCurrent * ((fibNext << 1) - fibCurrent)) % modValue
            fibDoublePlusOne = (fibCurrent * fibCurrent + fibNext * fibNext) % modValue

            if (n >> bitIndex) & 1:
                fibCurrent = fibDoublePlusOne
                fibnext = (fibDouble + fibDoublePlusOne) % modValue
            else:
                fibCurrent = fibDouble
                fibNext = fibDoublePlusOne

        return (fibCurrent << 1) % modValue