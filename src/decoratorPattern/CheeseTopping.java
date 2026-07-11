package decoratorPattern;

public class CheeseTopping extends ToppingDecorator{
    public CheeseTopping(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return basePizza.getDescription() + " with cheese";
    }

    @Override
    public double getCost() {
        return basePizza.getCost()+20;
    }
}
