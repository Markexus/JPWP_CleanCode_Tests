public class PriceCalculator {
    // Zadanie 4
    // Napisz test jednostkowy dla poniższej metody.
    // Użyj struktury given-when-then.
    // Sprawdź poprawność działania metody w każdym przypadku.

    public double applyDiscount(double price, double discountPercent) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Invalid discount");
        }
        return price - (price * (discountPercent / 100.0));
    }
}
