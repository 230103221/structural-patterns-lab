public abstract class TextDecorator implements TextComponent {
    protected final TextComponent wrapped;

    public TextDecorator(TextComponent wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String render() {
        return wrapped.render();
    }
}