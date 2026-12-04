import java.util.List;

public abstract class CartCalculatorDecorator implements CartCalculator {
    protected final CartCalculator wrapped;

    public CartCalculatorDecorator(CartCalculator wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public double calculateTotal(List<CartItem> items) {
        return wrapped.calculateTotal(items);
    }
}