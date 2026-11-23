// Leetcode 1352: Product of the Last K Numbers
// https://leetcode.com/problems/product-of-the-last-k-numbers/
// Solved on 23rd of November, 2026
class Solution {
    private final List<Integer> prefixProducts;

    public ProductOfNumbers() {
        this.prefixProducts = new ArrayList<>();
        this.prefixProducts.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            this.prefixProducts.clear();
            this.prefixProducts.add(1);
        } else {
            int lastProduct = this.prefixProducts.get(this.prefixProducts.size() - 1);
            this.prefixProducts.add(lastProduct * num);
        }
    }

    public int getProduct(int k) {
        int currentSize = this.prefixProducts.size();
        if (k >= currentSize) {
            return 0;
        }
        int totalProduct = this.prefixProducts.get(currentSize - 1);
        int priorProduct = this.prefixProducts.get(currentSize - 1 - k);
        return totalProduct / priorProduct;
    }
}