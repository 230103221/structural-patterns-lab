public interface PaymentGateway {
    PaymentResult charge(String accountId, long amountCents) throws PaymentGatewayException;
    PaymentResult refund(String transactionId) throws PaymentGatewayException;
}