public class CaramelDrizzle extends CondimentDecorator {
    public CaramelDrizzle(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Caramel Drizzle";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 0.75;
    }
}