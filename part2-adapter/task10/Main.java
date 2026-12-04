public class Main {
    private static void processOrder(PaymentGateway gateway, String customer, long cents) {
        try {
            PaymentResult chargeRes = gateway.charge(customer, cents);
            System.out.println("Charge -> " + chargeRes);

            PaymentResult refundRes = gateway.refund(chargeRes.toString().split("TX: ")[1].split(" ")[0]);
            System.out.println("Refund -> " + refundRes);
        } catch (PaymentGatewayException e) {
            System.out.println("Normalized Gateway Error -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        PaymentGateway stripe = new StripeSdkAdapter(new StripeSdk());
        PaymentGateway paypal = new PayPalLegacyAdapter(new PayPalLegacyApi());

        System.out.println("=== 1. Unified Stripe Flow ($45.50 = 4550 cents) ===");
        processOrder(stripe, "cus_9981", 4550);

        System.out.println("\n=== 2. Unified PayPal Flow ($45.50 = 4550 cents) ===");
        processOrder(paypal, "buyer@example.com", 4550);

        System.out.println("\n=== 3. Unified Exception Handling ($1500.00 exceeds PayPal limit) ===");
        processOrder(paypal, "buyer@example.com", 150000);
    }
}