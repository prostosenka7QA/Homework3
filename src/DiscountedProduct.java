public class DiscountedProduct extends Product {
    private double discount; // знижка у відсотках

    public DiscountedProduct(String name, double price, boolean available, double discount) {
        super(name, price, available);
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }
    public void setDiscount(double discount) {
        this.discount = discount;
    }

    // Розрахунок нової ціни зі знижкою
    public double calculateDiscountedPrice() {
        double akcia = (getPrice() * discount / 100);
        return getPrice() - akcia;
    }
}