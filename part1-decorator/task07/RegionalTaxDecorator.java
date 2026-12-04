import java.util.List;

public class RegionalTaxDecorator extends CartCalculatorDecorator {
    private final double taxRatePercent;

    public RegionalTaxDecorator(CartCalculator wrapped, double taxRatePercent) {
        super(wrapped);
        this.taxRatePercent = taxRatePercent;
    }

    @Override
    public double calculateTotal(List<CartItem> items) {
        double taxableAmount = super.calculateTotal(items);
        return taxableAmount * (1.0 + taxRatePercent / 100.0);
    }
}