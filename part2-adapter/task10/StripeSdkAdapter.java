public class StripeSdkAdapter implements PaymentGateway {
    private final StripeSdk stripeSdk;

    public StripeSdkAdapter(StripeSdk stripeSdk) {
        this.stripeSdk = stripeSdk;
    }

    @Override
    public PaymentResult charge(String accountId, long amountCents) throws PaymentGatewayException {
        try {
            StripeSdk.StripeCharge res = stripeSdk.createCharge(accountId, amountCents);
            String normalizedStatus = "succeeded".equalsIgnoreCase(res.stripeStatus) ? "COMPLETED" : "FAILED";
            return new PaymentResult("Stripe", res.id, normalizedStatus);
        } catch (StripeSdk.StripeApiException e) {
            throw new PaymentGatewayException("Stripe charge failed: " + e.getMessage(), e);
        }
    }

    @Override
    public PaymentResult refund(String transactionId) throws PaymentGatewayException {
        try {
            StripeSdk.StripeCharge res = stripeSdk.createRefund(transactionId);
            String normalizedStatus = "refunded".equalsIgnoreCase(res.stripeStatus) ? "REFUNDED" : "FAILED";
            return new PaymentResult("Stripe", res.id, normalizedStatus);
        } catch (StripeSdk.StripeApiException e) {
            throw new PaymentGatewayException("Stripe refund failed: " + e.getMessage(), e);
        }
    }
}