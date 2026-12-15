public class Product {
    String code;
    String name;
    double price;
    int stock;
    String category;

    // Task 1: shared counter and product id
    static int totalProducts = 0;
    int id;

    // Task 3: constants
    static final double VAT = 0.07;
    static final int LOW_STOCK = 5;
    static final int MAX_STOCK = 500;

    Product(String code, String name, double price, int stock, String category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
        // Task 1: count this product and give it an id
        totalProducts++;
        this.id = totalProducts;
    }

    Product(String code, String name, double price) {
        this(code, name, price, 0, "General");
    }

    void printInfo() {
        System.out.println(code + " " + name + " - " + price + " THB (stock: " + stock + ")");
    }

    double totalValue() {
        return price * stock;
    }

    // Task 3: use VAT constant
    double priceWithVat() {
        return price * (1 + VAT);
    }

    // Task 3: use LOW_STOCK constant
    boolean isLowStock() {
        return stock < LOW_STOCK;
    }

    // Task 3: use MAX_STOCK constant
    void restock(int amount) {
        if (amount <= 0) return;
        stock = stock + amount;
        if (stock > MAX_STOCK) stock = MAX_STOCK;
    }

    // Task 2: static methods
    static int getTotalProducts() {
        return totalProducts;
    }

    static Product cheaper(Product a, Product b) {
        if (b.price < a.price) return b;
        return a;
    }
}
