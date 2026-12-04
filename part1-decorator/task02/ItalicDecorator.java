public class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(TextComponent wrapped) {
        super(wrapped);
    }

    @Override
    public String render() {
        return "<i>" + wrapped.render() + "</i>";
    }
}