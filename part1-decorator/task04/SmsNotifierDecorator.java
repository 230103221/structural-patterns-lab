public class SmsNotifierDecorator extends BaseNotifierDecorator {
    private final String phoneNumber;

    public SmsNotifierDecorator(Notifier wrappedNotifier, String phoneNumber) {
        super(wrappedNotifier);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send(String alertMessage) {
        super.send(alertMessage);
        System.out.println("[SMS -> " + phoneNumber + "]: " + alertMessage);
    }
}