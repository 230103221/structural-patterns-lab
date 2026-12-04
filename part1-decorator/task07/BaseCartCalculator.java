import java.util.List;

public class BaseCartCalculator implements CartCalculator {
    @Override
    public double calculateTotal(List<CartItem> items) {
        double sum = 0.0;
        for (CartItem item : items) {
            sum += item.getSubtotal();
        }
        return sum;
    }
}