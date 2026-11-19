# Leetcode 2567: Minimum Score by Changng Two Elements
# https://leetcode.com/problems/minimum-score-by-chnaging-two-elemenets/
# Solved on 19th of November, 2026
class Solution:
    def minimizeSum(self, nums: list[int]) -> int:
        """
        Finds the minimum possible score of the array after changing two elements,
        where the score is the sum of the minimum and maximum absolute differences
        between any two elements.

        Args:
            nums (List[int]): The input list of integers with at least three elements.

        Returns:
            int: The minimum achievable score after modifying two elements.
        """
        minOne = float("inf")
        minTwo = float("inf")
        minThree = float("inf")
        maxOne = float("-inf")
        maxTwo = float("-inf")
        maxThree = float("-inf")

        for currentNum in nums:
            if currentNum < minOne:
                minThree = minTwo
                minTwo = minOne
                minOne = currentNum
            elif currentNum < minTwo:
                minThree = minTwo
                minTwo = currentNum
            elif currentNum < minThree:
                minThree = currentNum

            if currentNum > maxOne:
                maxThree = maxTwo
                maxTwo = maxOne
                maxOne = currentNum
            elif currentNum > maxTwo:
                maxThree = maxTwo
                maxTwo = currentNum
            elif currentNum > maxThree:
                maxThree = currentNum

        dropTwoSmallest = maxOne - minThree
        dropSmallestAndLargest = maxTwo - minTwo
        dropTwoLargest = maxThree - minOne

        return min(dropTwoSmallest, dropSmallestAndLargest, dropTwoLargest)