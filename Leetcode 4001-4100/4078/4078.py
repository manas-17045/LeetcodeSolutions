# Leetcode 4078: Three Fibonacci Sum
# https://leetcode.com/problems/three-fibonacci-sum/
# Solved on 14th of November, 2026
from math import isqrt


class Solution:
    def threeFibonacciSum(self, n: int) -> bool:
        """
        Determine whether a given integer can be expressed as the sum of three consecutive Fibonacci numbers.

        Args:
            n (int): The target positive integer to evaluate.

        Returns:
            bool: True if n equals the sum of three consecutive terms in the Fibonacci sequence, False otherwise.
        """
        def isPerfectSquare(targetVal: int) -> bool:
            if targetVal < 0:
                return False
            rootVal = isqrt(targetVal)
            return rootVal * rootVal == targetVal

        if n <= 0 or n % 2 != 0:
            return False

        halfVal = n // 2
        baseSquare = 5 * halfVal * halfVal
        plusFour = baseSquare + 4
        minusFour = baseSquare - 4

        return isPerfectSquare(plusFour) or isPerfectSquare(minusFour)