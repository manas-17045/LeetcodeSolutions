// Leetcode 4081: Prime Subset Selection II
// https://leetcode.com/problems/prime-subset-selection-ii/
// Solved on 17th of November, 2026
class Solution {
    public List<Integer> maxPrimeSubset(int n, int s) {
        boolean[] isPrime = new boolean[n + 1];
        for (int i = 2; i <= n; i++) {
            isPrime[i] = true;
        }
        
        for (int p = 2; p * p <= n; p++) {
            if (isPrime[p]) {
                for (int i = p * p; i <= n; i += p) {
                    isPrime[i] = false;
                }
            }
        }
        
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                primes.add(i);
            }
        }
        
        int m = primes.size();
        int[][] dp = new int[m + 1][s + 1];
        int inf = 1000000;
        
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= s; j++) {
                dp[i][j] = inf;
            }
        }
        dp[m][0] = 0;
        
        for (int i = m - 1; i >= 0; i--) {
            int p = primes.get(i);
            for (int j = 0; j <= s; j++) {
                dp[i][j] = dp[i + 1][j];
                if (j >= p && dp[i + 1][j - p] != inf) {
                    dp[i][j] = Math.min(dp[i][j], dp[i + 1][j - p] + 1);
                }
            }
        }
        
        int bestSum = 0;
        for (int j = s; j >= 1; j--) {
            if (dp[0][j] != inf) {
                bestSum = j;
                break;
            }
        }
        
        List<Integer> result = new ArrayList<>();
        if (bestSum == 0) {
            return result;
        }
        
        int currentSum = bestSum;
        int currentCount = dp[0][bestSum];
        
        for (int i = 0; i < m; i++) {
            int p = primes.get(i);
            if (currentSum >= p && dp[i + 1][currentSum - p] == currentCount - 1) {
                result.add(p);
                currentSum -= p;
                currentCount--;
            }
        }
        
        return result;
    }
}