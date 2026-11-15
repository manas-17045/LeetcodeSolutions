// Leetcode 4079: Prime Subset Selection I
// https://leetcode.com/problems/prime-subset-selection-i/
// Solved on 15th of November, 2026
class Solution {
    /**
     * Finds the maximum number of distinct prime numbers less than or equal to the given upper bound
     * whose total sum does not exceed the specified budget.
     *
     * @param n the inclusive upper bound for candidate prime numbers
     * @param s the maximum allowable sum of the selected prime numbers
     * @return a list of selected prime numbers in strictly increasing order maximizing the count
     */
    public List<Integer> maxPrimes(int n, int s) {
        List<Integer> result = new ArrayList<>();
        int limit = Math.min(n, s);
        if (limit < 2) {
            return result;
        }

        result.add(2);
        int remainingSum = s - 2;
        int maxIndex = (limit - 1) >> 1;
        int[] composite = new int[(maxIndex >> 5) + 1];

        for (int index = 1; index <= maxIndex; index++) {
            int prime = (index << 1) + 1;
            if (prime > remainingSum) {
                break;
            }
            if ((composite[index >> 5] & (1 << (index & 31))) == 0) {
                result.add(prime);
                remainingSum -= prime;
                if ((long) prime * prime <= limit) {
                    for (int multipleIndex = 2 * index * (index + 1); multipleIndex <= maxIndex; multipleIndex += prime) {
                        composite[multipleIndex >> 5] |= 1 << (multipleIndex & 31);
                    }
                }
            }
        }

        return result;
    }
}