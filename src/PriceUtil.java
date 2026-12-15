// Task 4: utility class with only static methods
public class PriceUtil {
    // Task 4: prevent creating an object
    private PriceUtil() { }

    // Task 4: price with VAT
    static double withVat(double price) {
        return price * (1 + Product.VAT);
    }

    // Task 4: apply discount percent (0 to 100)
    static double applyDiscount(double price, int percent) {
        if (percent < 0 || percent > 100) return price;
        return price * (100 - percent) / 100;
    }

    // Task 4: format amount as Baht
    static String toBaht(double amount) {
        return String.format("%.2f THB", amount);
    }
}
