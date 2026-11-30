class Cashier {

    /*
     * Day 70 - LeetCode
     * Problem: Cashier
     *
     * Approach:
     * 1. Store product prices in an array for O(1) lookup.
     * 2. Maintain a counter to track the number of customers.
     * 3. Calculate the total bill using product prices and quantities.
     * 4. Apply the discount to every nth customer.
     * 5. Return the final bill as a double.
     *
     * Time Complexity: O(p) per getBill() call
     * Space Complexity: O(1) for the fixed-size price array
     *
     * Date Solved: 30 November 2026
     */

    private int n;
    private int discount;
    private int count;
    private int[] price;

    public Cashier(
            int n,
            int discount,
            int[] products,
            int[] prices) {

        this.n = n;
        this.discount = discount;
        this.count = 0;

        price = new int[201];

        // Store prices using product IDs as indices.
        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double total = 0;

        // Calculate the total bill.
        for (int i = 0; i < product.length; i++) {
            total += (double) price[product[i]] * amount[i];
        }

        // Apply discount to every nth customer.
        if (count % n == 0) {
            return total * (100 - discount) / 100.0;
        }

        return total;
    }
}
