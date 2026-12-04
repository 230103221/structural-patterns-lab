public abstract class BaseNotifierDecorator implements Notifier {
    protected final Notifier wrappedNotifier;

    public BaseNotifierDecorator(Notifier wrappedNotifier) {
        this.wrappedNotifier = wrappedNotifier;
    }

    @Override
    public void send(String alertMessage) {
        wrappedNotifier.send(alertMessage);
    }
}