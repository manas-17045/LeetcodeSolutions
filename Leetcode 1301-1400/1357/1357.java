// Leetcode 1357: Apply Discount Every n Orders
// https://leetcode.com/problems/apply-discount-every-n-orders/
// Solved on 30th of November, 2026
class Cachier {

    private int discountInterval;
    private double discountMultiplier;
    private int customerCount;
    private int[] productPrices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discountInterval = n;
        this.discountMultiplier = (100.0 - discount) / 100.0;
        this.customerCount = 0;
        this.productPrices = new int[201];

        for (int i = 0; i < products.length; i++) {
            this.productPrices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        int subtotal = 0;

        for (int i = 0; i < product.length; i++) {
            subtotal += this.productPrices[product[i]] * amount[i];
        }

        this.customerCount++;

        if (this.customerCount == this.discountInterval) {
            this.customerCount = 0;
            return subtotal * this.discountMultiplier;
        }

        return subtotal;
    }
}