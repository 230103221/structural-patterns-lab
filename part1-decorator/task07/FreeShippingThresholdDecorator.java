import java.util.List;

public class FreeShippingThresholdDecorator extends CartCalculatorDecorator {
    private final double freeShippingThreshold;
    private final double shippingFee;

    public FreeShippingThresholdDecorator(CartCalculator wrapped, double freeShippingThreshold, double shippingFee) {
        super(wrapped);
        this.freeShippingThreshold = freeShippingThreshold;
        this.shippingFee = shippingFee;
    }

    @Override
    public double calculateTotal(List<CartItem> items) {
        double postDiscountSubtotal = super.calculateTotal(items);
        if (postDiscountSubtotal >= freeShippingThreshold) {
            return postDiscountSubtotal;
        }
        return postDiscountSubtotal + shippingFee;
    }
}