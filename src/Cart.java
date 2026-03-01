import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addProduct(Product p) {
        items.add(p);
        System.out.println("[CART] Added: " + p.getName());
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public void displayCart() {
        for (Product p : items) {
            p.showDetails();
        }
    }
}