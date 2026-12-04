public class SlackWebhookDecorator extends BaseNotifierDecorator {
    private final String slackChannel;

    public SlackWebhookDecorator(Notifier wrappedNotifier, String slackChannel) {
        super(wrappedNotifier);
        this.slackChannel = slackChannel;
    }

    @Override
    public void send(String alertMessage) {
        super.send(alertMessage);
        System.out.println("[SLACK -> #" + slackChannel + "]: " + alertMessage);
    }
}