public class PaymentResult {
    private final String provider;
    private final String transactionId;
    private final String status;

    public PaymentResult(String provider, String transactionId, String status) {
        this.provider = provider;
        this.transactionId = transactionId;
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("[%s] TX: %s | Status: %s", provider, transactionId, status);
    }
}