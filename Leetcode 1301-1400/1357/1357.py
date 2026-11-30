# Leetcode 1357: Apply Discount Every n Orders
# https://leetcode.com/problems/apply-discount-every-n-orders/
# Solved on 30th of November, 2026
class Solution:
    
    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]) -> int:
        self.discountInterval = n
        self.discountFactor = (100 - discount) / 100.0
        self.orderCount = 0
        self.priceMap = {
            productId: unitPrice
            for productId, unitPrice in zip(products, prices)
        }

    def getBill(self, product: list[int], amount: list[int]) -> float:
        self.orderCount += 1
        totalBill = 0

        for productId, itemAmount in zip(product, amount):
            totalBill += self.priceMap[productId] * itemAmount

        if self.orderCount % self.discountInterval == 0:
            return totalBill * self.discountFactor

        return float(totalBill)