public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(int id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void showDetails() {
        System.out.println("[Tech] " + getName() + " | Price: $" + getPrice() + " | Warranty: " + warrantyMonths + " months");
    }
}