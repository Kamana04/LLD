package abstractFactoryPattern;

//Step 6: Factory Provider
public class CarFactoryProvider {
    public CarFactory getFactory(CarType type, String brand) {
        switch (type) {
            case LUXURY:
                return new LuxuryCarFactory(brand);
            case ECONOMY:
                return new EconomyCarFactory(brand);
            default:
                throw new IllegalArgumentException("Invalid car type");
        }

    }
}
