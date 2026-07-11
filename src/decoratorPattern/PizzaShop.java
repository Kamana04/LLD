package decoratorPattern;

public class PizzaShop {
    public static void main(String[] args) {
        BasePizza pizza = new PlainPizza();
        System.out.println("Plain Pizza: " + pizza.getDescription() + " $" + pizza.getCost());

        //add toppings with cheese
        BasePizza pizza1 = new CheeseTopping(new PlainPizza());
        System.out.println("Pizza with cheese: " + pizza1.getDescription() + " $" + pizza1.getCost());

        BasePizza pizza2 = new FarmHouse();
        System.out.println("FarmHouse: " + pizza2.getDescription() + " $" + pizza2.getCost());

        BasePizza pizza3 = new MushroomTopping(new CheeseTopping(new FarmHouse()));
        System.out.println("FarmHouse with cheese and mushroom: " + pizza3.getDescription() + " $" + pizza3.getCost());
    }
}
