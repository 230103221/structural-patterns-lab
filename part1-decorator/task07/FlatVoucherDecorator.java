import java.util.List;

public class FlatVoucherDecorator extends CartCalculatorDecorator {
    private final double voucherAmount;

    public FlatVoucherDecorator(CartCalculator wrapped, double voucherAmount) {
        super(wrapped);
        this.voucherAmount = voucherAmount;
    }

    @Override
    public double calculateTotal(List<CartItem> items) {
        double current = super.calculateTotal(items);
        return Math.max(0.0, current - voucherAmount);
    }
}