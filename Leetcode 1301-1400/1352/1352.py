# Leetcode 1352: Product of the Last K Numbers
# https://leetcode.com/problems/product-of-the-last-k-numbers/
# Solved on 23rd of November, 2026
class ProductOfNumbers:

    def __init__(self):
        self.prefixProducts = [1]

    def add(self, num: int) -> None:
        if num == 0:
            self.prefixProducts = [1]
        else:
            self.prefixProducts.append(self.prefixProducts[-1] * num)

    def getProduct(self, k: int) -> int:
        validCount = len(self.prefixProducts)
        if k >= validCount:
            return 0
        return self.prefixProducts[-1] // self.prefixProducts[-1 - k]