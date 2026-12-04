public class PayPalLegacyAdapter implements PaymentGateway {
    private final PayPalLegacyApi payPalApi;

    public PayPalLegacyAdapter(PayPalLegacyApi payPalApi) {
        this.payPalApi = payPalApi;
    }

    @Override
    public PaymentResult charge(String accountId, long amountCents) throws PaymentGatewayException {
        try {
            // Конвертируем центы в доллары для устаревшего API
            double amountDollars = amountCents / 100.0;
            int code = payPalApi.executeDollarPayment(accountId, amountDollars);
            if (code != 100) {
                throw new PaymentGatewayException("PayPal declined transaction with status code: " + code);
            }
            return new PaymentResult("PayPal", payPalApi.getLastReference(), "COMPLETED");
        } catch (PayPalLegacyApi.PayPalSoapFault e) {
            throw new PaymentGatewayException("PayPal SOAP error [" + e.faultCode + "]: " + e.getMessage(), e);
        }
    }

    @Override
    public PaymentResult refund(String transactionId) throws PaymentGatewayException {
        try {
            int code = payPalApi.reverseTransaction(transactionId);
            String normalizedStatus = (code == 200) ? "REFUNDED" : "FAILED";
            return new PaymentResult("PayPal", transactionId, normalizedStatus);
        } catch (PayPalLegacyApi.PayPalSoapFault e) {
            throw new PaymentGatewayException("PayPal refund error [" + e.faultCode + "]: " + e.getMessage(), e);
        }
    }
}