public class UpperCaseDecorator extends TextDecorator {
    public UpperCaseDecorator(TextComponent wrapped) {
        super(wrapped);
    }

    @Override
    public String render() {
        return wrapped.render().toUpperCase();
    }
}