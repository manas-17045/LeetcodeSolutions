// Leetcode 3505: Minimum Operations to Make Elements Within K Subarrays Equal
// https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/
// Solved on 4th of November, 2026
import java.util.Arrays;

class Solution {
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        int[] uniqueVals = nums.clone();
        Arrays.sort(uniqueVals);
        int u = 0;
        
        for (int i = 0; i < n; i++) {
            if (i == 0 || uniqueVals[i] != uniqueVals[i - 1]) {
                uniqueVals[u++] = uniqueVals[i];
            }
        }
        
        int[] countBit = new int[u + 1];
        long[] sumBit = new long[u + 1];
        int wSize = n - x + 1;
        long[] windowCost = new long[wSize];
        long totalSum = 0;
        int highestBit = Integer.highestOneBit(u);
        
        for (int i = 0; i < n; i++) {
            int val = nums[i];
            int uIdx = Arrays.binarySearch(uniqueVals, 0, u, val) + 1;
            
            for (int idx = uIdx; idx <= u; idx += idx & -idx) {
                countBit[idx] += 1;
                sumBit[idx] += val;
            }
            totalSum += val;
            
            if (i >= x) {
                int oldVal = nums[i - x];
                int oldIdx = Arrays.binarySearch(uniqueVals, 0, u, oldVal) + 1;
                
                for (int idx = oldIdx; idx <= u; idx += idx & -idx) {
                    countBit[idx] -= 1;
                    sumBit[idx] -= oldVal;
                }
                totalSum -= oldVal;
            }
            
            if (i >= x - 1) {
                int target = (x + 1) / 2;
                int idx = 0;
                
                for (int step = highestBit; step > 0; step >>= 1) {
                    int nextIdx = idx + step;
                    if (nextIdx <= u && countBit[nextIdx] < target) {
                        idx = nextIdx;
                        target -= countBit[idx];
                    }
                }
                
                int medIdx = idx + 1;
                long medVal = uniqueVals[medIdx - 1];
                long c1 = 0;
                long s1 = 0;
                
                for (int curr = medIdx; curr > 0; curr -= curr & -curr) {
                    c1 += countBit[curr];
                    s1 += sumBit[curr];
                }
                
                long c2 = x - c1;
                long s2 = totalSum - s1;
                windowCost[i - x + 1] = (c1 * medVal - s1) + (s2 - c2 * medVal);
            }
        }
        
        long[] prev = new long[wSize];
        long[] dpCurr = new long[wSize];
        long maxVal = 1000000000000000000L;
        
        for (int j = 1; j <= k; j++) {
            Arrays.fill(dpCurr, maxVal);
            
            for (int i = (j - 1) * x; i < wSize; i++) {
                long costToUsePrev = (j == 1) ? 0 : prev[i - x];
                long currentCost = windowCost[i] + costToUsePrev;
                
                if (i == (j - 1) * x) {
                    dpCurr[i] = currentCost;
                } else {
                    dpCurr[i] = Math.min(dpCurr[i - 1], currentCost);
                }
            }
            
            long[] temp = prev;
            prev = dpCurr;
            dpCurr = temp;
        }
        
        return prev[wSize - 1];
    }
}