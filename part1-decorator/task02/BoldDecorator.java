public class BoldDecorator extends TextDecorator {
    public BoldDecorator(TextComponent wrapped) {
        super(wrapped);
    }

    @Override
    public String render() {
        return "<b>" + wrapped.render() + "</b>";
    }
}