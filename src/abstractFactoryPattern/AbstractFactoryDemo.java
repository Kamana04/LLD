package abstractFactoryPattern;

//Step 7: Client Application
public class AbstractFactoryDemo {
    public static void main(String[] args) {
        System.out.println("-----Abstract Factory-----");

        //get factory provider
        CarFactoryProvider factoryProvider = new CarFactoryProvider();

        // get economy car factory
        CarFactory economyCar = factoryProvider.getFactory(CarType.ECONOMY, "Honda");
        economyCar.produceCompleteVehicle();

        // get Luxury car factory
        CarFactory luxuryCar = factoryProvider.getFactory(CarType.LUXURY, "Tesla");
        luxuryCar.produceCompleteVehicle();
    }
}
