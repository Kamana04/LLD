package decoratorPattern;

public class PlainPizza implements BasePizza {
    @Override
    public String getDescription() {
        return "PlainPizza";
    }

    @Override
    public double getCost() {
        return 200.00;
    }
}
