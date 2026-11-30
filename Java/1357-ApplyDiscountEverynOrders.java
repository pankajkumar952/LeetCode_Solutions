
class Cashier {
    private int n;
    private int discount;
    private int count;
    private int[] priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.priceMap = new int[201];

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += (double) priceMap[product[i]] * amount[i];
        }

        count++;

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}

