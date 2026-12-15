// A utility class: only static methods, and nobody can create an object.
public class PriceUtil {
    // prevent creating an object
    private PriceUtil() { }

    // price with VAT
    static double withVat(double price) {
        return price * (1 + Product.VAT);
    }

    // apply discount percent (0 to 100)
    static double applyDiscount(double price, int percent) {
        if (percent < 0 || percent > 100) return price;
        return price * (100 - percent) / 100;
    }

    // format amount as Baht
    static String toBaht(double amount) {
        return String.format("%.2f THB", amount);
    }
}
