// Task 6
public class Main {
    public static void main(String[] args) {
        // Task 6: create products
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", 250.0, 3, "Bags");

        // Task 6: print output using class names for static members
        System.out.println("Products created: " + Product.getTotalProducts());
        System.out.println("P003 id: " + p3.id);
        System.out.println("Pen with VAT: " + PriceUtil.toBaht(PriceUtil.withVat(p2.price)));
        System.out.println("Bag low stock: " + p3.isLowStock());
        System.out.println("Bag 20% off: " + PriceUtil.toBaht(PriceUtil.applyDiscount(p3.price, 20)));
        System.out.println("Cheaper: " + Product.cheaper(p1, p2).name);
    }
}
