public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing MyBazaar System...\n");

        // 1. Müşteri oluştur
        Customer user1 = new Customer("Efekan");

        // 2. Ürünleri oluştur
        Clothing tshirt = new Clothing(101, "Athletic Cut T-Shirt", 19.99, "M");
        Electronics console = new Electronics(201, "PlayStation 5", 499.00, 24);
        Electronics pc = new Electronics(202, "Mac mini M4", 599.00, 24);

        // 3. Ürünleri müşterinin sepetine ekle
        user1.getCart().addProduct(tshirt);
        user1.getCart().addProduct(console);
        user1.getCart().addProduct(pc);

        // 4. Polimorfizm ve Interface Testi: Mac mini'ye %10 indirim yapalım
        System.out.println("\n[SYSTEM] Applying 10% discount to Mac mini M4...");
        pc.applyDiscount(10);

        // 5. Satın alma işlemini tamamla
        user1.checkout();
    }
}