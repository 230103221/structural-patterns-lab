import java.util.UUID;

public class PayPalLegacyApi {
    public static class PayPalSoapFault extends Exception {
        public final int faultCode;

        public PayPalSoapFault(int faultCode, String message) {
            super(message);
            this.faultCode = faultCode;
        }
    }

    private String lastReference;

    // Принимает доллары (double) и возвращает числовой код статуса (100 = успех)
    public int executeDollarPayment(String email, double amountDollars) throws PayPalSoapFault {
        if (amountDollars > 1000.0) {
            throw new PayPalSoapFault(5001, "PayPal Legacy limit exceeded");
        }
        if (amountDollars <= 0) {
            return 400; // Bad Request
        }
        this.lastReference = "PP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return 100; // Approved
    }

    public String getLastReference() {
        return lastReference;
    }

    public int reverseTransaction(String ppReference) throws PayPalSoapFault {
        if (ppReference == null || !ppReference.startsWith("PP-")) {
            throw new PayPalSoapFault(4040, "Unknown PayPal reference");
        }
        return 200; // Reversed
    }
}