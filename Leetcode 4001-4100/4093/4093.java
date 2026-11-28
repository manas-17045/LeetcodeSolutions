// Leetcode 4093: Maximize Sum After At Most K Digit Rearrangements
// https://leetcode.com/problems/maximize-sum-after-at-most-k-digit-rearrangements/
// Solved on 28th of November, 2026
import java.util.PriorityQueue;

class Solution {
    /**
     * Computes the maximum possible sum of the array after rearranging the
     * decimal digits of at most k elements to maximize their individual values.
     *
     * @param nums the input array of positive integers
     * @param k the maximum number of elements whose digits can be rearranged
     * @return the maximum achievable sum of the array after at most k operations
     */
    public long maximizeSum(int[] nums, int k) {
        long totalSum = 0;
        int[] digitCounts = new int[10];
        PriorityQueue<Long> minHeap = new PriorityQueue<>(k);

        for (int num : nums) {
            totalSum += num;

            int temp = num;
            while (temp > 0) {
                digitCounts[temp % 10]++;
                temp /= 10;
            }

            long rearranged = 0;
            for (int digit = 9; digit >= 0; digit--) {
                while (digitCounts[digit] > 0) {
                    rearranged = rearranged * 10 + digit;
                    digitCounts[digit]--;
                }
            }

            long gain = rearranged - num;
            if (gain > 0) {
                if (minHeap.size() < k) {
                    minHeap.offer(gain);
                } else if (gain > minHeap.peek()) {
                    minHeap.poll();
                    minHeap.offer(gain);
                }
            }
        }

        while (!minHeap.isEmpty()) {
            totalSum += minHeap.poll();
        }

        return totalSum;
    }
}