import java.util.UUID;

public class StripeSdk {
    public static class StripeApiException extends RuntimeException {
        public StripeApiException(String msg) {
            super(msg);
        }
    }

    public static class StripeCharge {
        public final String id;
        public final String stripeStatus; // например, "succeeded"

        public StripeCharge(String id, String stripeStatus) {
            this.id = id;
            this.stripeStatus = stripeStatus;
        }
    }

    public StripeCharge createCharge(String customerId, long cents) {
        if (cents <= 0) {
            throw new StripeApiException("Stripe error: amount_cents must be positive");
        }
        String txId = "ch_" + UUID.randomUUID().toString().substring(0, 8);
        return new StripeCharge(txId, "succeeded");
    }

    public StripeCharge createRefund(String chargeId) {
        if (chargeId == null || !chargeId.startsWith("ch_")) {
            throw new StripeApiException("Stripe error: invalid charge ID " + chargeId);
        }
        return new StripeCharge(chargeId, "refunded");
    }
}