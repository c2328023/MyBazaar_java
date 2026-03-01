public class Customer {
    private String name;
    private Cart cart;

    public Customer(String name) {
        this.name = name;
        this.cart = new Cart(); // Müşteri oluştuğunda sepeti de otomatik oluşur
    }

    public Cart getCart() {
        return cart;
    }

    public void checkout() {
        System.out.println("\n--- Checkout Receipt for " + name + " ---");
        cart.displayCart();
        System.out.println("-----------------------------------");
        System.out.println("Total Amount Due: $" + String.format("%.2f", cart.calculateTotal()));
    }
}