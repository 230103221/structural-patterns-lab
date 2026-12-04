public class InAppNotifier implements Notifier {
    private final String recipientUser;

    public InAppNotifier(String recipientUser) {
        this.recipientUser = recipientUser;
    }

    @Override
    public void send(String alertMessage) {
        System.out.println("[IN-APP -> @" + recipientUser + "]: " + alertMessage);
    }
}