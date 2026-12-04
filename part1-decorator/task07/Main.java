import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<CartItem> cart = List.of(
                new CartItem("Mechanical Keyboard", 90.00, 1),
                new CartItem("Wireless Mouse", 30.00, 1)
        );
        CartCalculator checkoutCalculator = new RegionalTaxDecorator(
                new FreeShippingThresholdDecorator(
                        new FlatVoucherDecorator(
                                new PercentageCouponDecorator(
                                        new BaseCartCalculator(),
                                        10.0
                                ),
                                15.0
                        ),
                        100.0,
                        12.0
                ),
                8.0
        );

        System.out.printf("Base Subtotal: $%.2f%n", new BaseCartCalculator().calculateTotal(cart));
        System.out.printf("Final Checkout Total: $%.2f%n", checkoutCalculator.calculateTotal(cart));
    }
}