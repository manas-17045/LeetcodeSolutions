# Leetcode 4079: Prime Subset Selection I
# https://leetcode.com/problems/prime-subset-selection-i/
# Solved on 15th of November, 2026
class Solution:
    def maxPrimes(self, n: int, s: int) -> list[int]:
        """
        Select the maximum number of distinct prime numbers less than or equal to n
        whose total sum does not exceed s, returned in strictly increasing order.

        Parameters:
            n (int): The upper inclusive bound for candidate prime numbers.
            s (int): The maximum allowed sum of the selected prime numbers.

        Returns:
            list[int]: A list of selected prime numbers in increasing order.
        """
        if n < 2 or s < 2:
            return []

        selectedPrimes = [2]
        currentSum = 2
        upperLimit = min(n, s)
        halfSize = (upperLimit - 1) // 2
        isOddPrime = bytearray(b"\x01") * halfSize

        for idx in range(halfSize):
            if isOddPrime[idx]:
                primeVal = 2 * idx + 3
                startIdx = 2 * idx * idx + 6 * idx + 3
                if startIdx >= halfSize:
                    break
                markCount =  (halfSize - 1 - startIdx) // primeVal + 1
                isOddPrime[startIdx::primeVal] = b"\x00" * markCount

        for idx in range(halfSize):
            if isOddPrime[idx]:
                primeVal = 2 * idx + 3
                if currentSum + primeVal > s:
                    break
                currentSum += primeVal
                selectedPrimes.append(primeVal)

        return selectedPrimes