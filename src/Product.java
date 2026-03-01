public abstract class Product implements IDiscountable {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public void applyDiscount(double percentage) {
        double discountAmount = this.price * (percentage / 100);
        this.price -= discountAmount;
    }

    public abstract void showDetails();
}