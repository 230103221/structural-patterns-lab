public class Main {
    public static void main(String[] args) {
        TextComponent raw = new PlainText("Hello Decorator Pattern");
        System.out.println("Plain: " + raw.render());

        TextComponent order1 = new BoldDecorator(
                                 new ItalicDecorator(
                                     new UpperCaseDecorator(raw)));
        System.out.println("Order 1 (Bold -> Italic -> Upper): " + order1.render());
        TextComponent order2 = new UpperCaseDecorator(
                                 new BoldDecorator(
                                     new ItalicDecorator(raw)));
        System.out.println("Order 2 (Upper -> Bold -> Italic): " + order2.render());
    }
}