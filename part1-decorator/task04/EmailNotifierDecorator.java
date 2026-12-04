public class EmailNotifierDecorator extends BaseNotifierDecorator {
    private final String emailAddress;

    public EmailNotifierDecorator(Notifier wrappedNotifier, String emailAddress) {
        super(wrappedNotifier);
        this.emailAddress = emailAddress;
    }

    @Override
    public void send(String alertMessage) {
        super.send(alertMessage);
        System.out.println("[EMAIL -> " + emailAddress + "]: " + alertMessage);
    }
}