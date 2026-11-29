// Leetcode 4094: Count Frequency Staircase Subarrays I
// https://leetcode.com/problems/count-frequency-staircase-subarrays-i/
// Solved on 29th of November, 2026
import java.util.Arrays;

class Solution {
    /**
     * Counts the number of contiguous frequency staircase subarrays in the given array.
     * A subarray with k distinct values is a frequency staircase if the distinct values,
     * ordered by their first appearance, occur 1, 2, ..., k times respectively.
     *
     * @param nums the input array of integers
     * @return the total number of frequency staircase subarrays
     */
    public int countStaircase(int[] nums) {
        int length = nums.length;
        int[] sortedValues = nums.clone();
        Arrays.sort(sortedValues);

        int uniqueCount = 0;
        for (int value : sortedValues) {
            if (uniqueCount == 0 || value != sortedValues[uniqueCount - 1]) {
                sortedValues[uniqueCount++] = value;
            }
        }

        int[] compressedIds = new int[length];
        int[] totalOccurrences = new int[uniqueCount];
        for (int i = 0; i < length; i++) {
            int id = Arrays.binarySearch(sortedValues, 0, uniqueCount, nums[i]);
            compressedIds[i] = id;
            totalOccurrences[id]++;
        }

        int[] startOffsets = new int[uniqueCount + 1];
        for (int id = 0; id < uniqueCount; id++) {
            startOffsets[id + 1] = startOffsets[id] + totalOccurrences[id];
        }

        int[] positions = new int[length];
        int[] writeCursor = startOffsets.clone();
        for (int i = 0; i < length; i++) {
            int id = compressedIds[i];
            positions[writeCursor[id]++] = i;
        }

        int totalSubarrays = length;
        int[] frequencies = new int[uniqueCount];
        int[] cursors = new int[uniqueCount];
        int[] freqCounts = new int[length + 2];
        int[] freqXors = new int[length + 2];
        boolean[] pairOrdered = new boolean[uniqueCount + 1];

        for (int distinctTarget = 2; distinctTarget <= uniqueCount; distinctTarget++) {
            int windowSize = distinctTarget * (distinctTarget + 1) / 2;
            if (windowSize > length) {
                break;
            }

            Arrays.fill(frequencies, 0);
            Arrays.fill(freqCounts, 0, windowSize + 2, 0);
            Arrays.fill(freqXors, 0, windowSize + 2, 0);
            Arrays.fill(pairOrdered, 0, distinctTarget, false);
            System.arraycopy(startOffsets, 0, cursors, 0, uniqueCount);

            int[] state = new int[2];

            for (int right = 0; right < windowSize; right++) {
                int incomingId = compressedIds[right];
                int oldFreq = frequencies[incomingId];
                int newFreq = oldFreq + 1;
                frequencies[incomingId] = newFreq;
                applyFrequencyChange(
                    incomingId,
                    oldFreq,
                    newFreq,
                    distinctTarget,
                    freqCounts,
                    freqXors,
                    cursors,
                    positions,
                    pairOrdered,
                    state
                );
            }

            if (state[0] == distinctTarget && state[1] == distinctTarget - 1) {
                totalSubarrays++;
            }

            for (int left = 0; left + windowSize < length; left++) {
                int incomingId = compressedIds[left + windowSize];
                int incomingOldFreq = frequencies[incomingId];
                int incomingNewFreq = incomingOldFreq + 1;
                frequencies[incomingId] = incomingNewFreq;
                applyFrequencyChange(
                    incomingId,
                    incomingOldFreq,
                    incomingNewFreq,
                    distinctTarget,
                    freqCounts,
                    freqXors,
                    cursors,
                    positions,
                    pairOrdered,
                    state
                );

                int outgoingId = compressedIds[left];
                int outgoingOldFreq = frequencies[outgoingId];
                int outgoingNewFreq = outgoingOldFreq - 1;
                frequencies[outgoingId] = outgoingNewFreq;
                cursors[outgoingId]++;
                applyFrequencyChange(
                    outgoingId,
                    outgoingOldFreq,
                    outgoingNewFreq,
                    distinctTarget,
                    freqCounts,
                    freqXors,
                    cursors,
                    positions,
                    pairOrdered,
                    state
                );

                if (state[0] == distinctTarget && state[1] == distinctTarget - 1) {
                    totalSubarrays++;
                }
            }
        }

        return totalSubarrays;
    }

    private void applyFrequencyChange(int id, int oldFreq, int newFreq, int distinctTarget, int[] freqCounts, int[] freqXors, int[] cursors, int[] positions, boolean[] pairOrdered, int[] state) {
        if (oldFreq >= 1) {
            if (oldFreq <= distinctTarget && freqCounts[oldFreq] == 1) {
                state[0]--;
            }
            freqCounts[oldFreq]--;
            freqXors[oldFreq] ^= id;
            if (oldFreq <= distinctTarget && freqCounts[oldFreq] == 1) {
                state[0]++;
            }
        }

        if (newFreq >= 1) {
            if (newFreq <= distinctTarget && freqCounts[newFreq] == 1) {
                state[0]--;
            }
            freqCounts[newFreq]++;
            freqXors[newFreq] ^= id;
            if (newFreq <= distinctTarget && freqCounts[newFreq] == 1) {
                state[0]++;
            }
        }

        int minAffected = Math.min(oldFreq, newFreq) - 1;
        int maxAffected = Math.max(oldFreq, newFreq);
        for (int freq = minAffected; freq <= maxAffected; freq++) {
            if (freq >= 1 && freq < distinctTarget) {
                boolean isOrdered = freqCounts[freq] == 1
                    && freqCounts[freq + 1] == 1
                    && positions[cursors[freqXors[freq]]] < positions[cursors[freqXors[freq + 1]]];
                if (isOrdered != pairOrdered[freq]) {
                    pairOrdered[freq] = isOrdered;
                    state[1] += isOrdered ? 1 : -1;
                }
            }
        }
    }
}