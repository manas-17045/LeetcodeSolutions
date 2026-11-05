// Leetcode 1385: Find the Distance Value Between Two Arrays
// https://leetcode.com/problems/find-the-distance-value-between-two-arrays/
// Solved on 5th of November, 2026
import java.util.Arrays;

class Solution {
    /**
     * Calculates the distance value between two integer arrays.
     * The distance value represents the number of elements in arr1
     * that do not have any element in arr2 within the distance threshold d.
     *
     * @param arr1 the first integer array
     * @param arr2 the second integer array
     * @param d the maximum distance threshold
     * @return the number of elements in arr1 satisfying the condition
     */
    public int findTheDistanceValue(int[] arr1, int arr2, int d) {
        Arrays.sort(arr2);
        int distanceValue = 0;

        for (int num : arr1) {
            if (hasNoElementInRange(arr2, num - d, num + d)) {
                distanceValue++;
            }
        }

        return distanceValue;
    }

    private boolean hasNoElementInRange(int[] arr, int low, int high) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] >= low && arr[mid] <= high) {
                return false;
            } else if (arr[mid] < low) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return true;
    }
}