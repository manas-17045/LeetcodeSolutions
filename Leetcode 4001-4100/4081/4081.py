# Leetcode 4081: Prime Subset Selection II
# https://leetcode.com/problems/prime-subset-selection-ii/
# Solved on 17th of November, 2026
class Solution:
    def maxPrimeSubset(self, n: int, s: int) -> list[int]:

        def getPrimes(limit):
            if limit < 2:
                return []

            isPrime = [True] * (limit + 1)
            isPrime[0] = False
            isPrime[1] = False

            for p in range(2, int(limit**0.5) + 1):
                if isPrime[p]:
                    for multiple in range(p * p, limit + 1, p):
                        isPrime[multiple] = False

            return [p for p in range(2, limit + 1) if isPrime[p]]

        primesList = getPrimes(n)
        numPrimes = len(primesList)

        if numPrimes == 0:
            return []

        dp = [[float('inf')] * (s + 1) for _ in range(numPrimes + 1)]
        dp[numPrimes][0] = 0

        for i in range(numPrimes - 1, -1, -1):
            for currentSum in range(s + 1):
                dp[i][currentSum] = dp[i + 1][currentSum]

                if currentSum >= primesList[i]:
                    pickCount = dp[i + 1][currentSum - primesList[i]] + 1

                    if pickCount < dp[i][currentSum]:
                        dp[i][currentSum] = pickCount

        bestSum = -1
        
        for targetSum in range(s, 0, -1):
            if dp[0][targetSum] != float('inf'):
                bestSum = targetSum
                break

        if bestSum == -1:
            return[]

        result = []
        currentSum = bestSum
        currentCount = dp[0][bestSum]

        for i in range(numPrimes):
            if currentCount == 0:
                break

            if currentSum >= primesList[i] and dp[i + 1][currentSum - primesList[i]] == currentCount - 1:
                result.append(primesList[i])
                currentSum -= primesList[i]
                currentCount -= 1

        return result