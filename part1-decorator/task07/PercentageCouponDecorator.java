import java.util.List;

public class PercentageCouponDecorator extends CartCalculatorDecorator {
    private final double discountPercent;

    public PercentageCouponDecorator(CartCalculator wrapped, double discountPercent) {
        super(wrapped);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateTotal(List<CartItem> items) {
        double current = super.calculateTotal(items);
        return current * (1.0 - discountPercent / 100.0);
    }
}