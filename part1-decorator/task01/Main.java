public class Main {
    public static void main(String[] args) {
        Beverage order1 = new HouseBlend();
        System.out.printf("Order 1: %s | Total: $%.2f%n", order1.getDescription(), order1.getCost());

        Beverage order2 = new DarkRoast();
        order2 = new SteamedMilk(order2);
        order2 = new WhippedCream(order2);
        System.out.printf("Order 2: %s | Total: $%.2f%n", order2.getDescription(), order2.getCost());

        Beverage order3 = new WhippedCream(
                            new CaramelDrizzle(
                                new CaramelDrizzle(
                                    new SteamedMilk(
                                        new HouseBlend()))));
        System.out.printf("Order 3: %s | Total: $%.2f%n", order3.getDescription(), order3.getCost());
    }
}