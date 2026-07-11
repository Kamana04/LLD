package abstractFactoryPattern;

// Step 4: Abstract Factory interface
public interface CarFactory {

    //Factory methods
    CarInterior createInterior();
    CarExterior createExterior();

    //template method that uses all factory methods
    default void produceCompleteVehicle() {
        System.out.println("Producing complete vehicle...");
        //create all components
        CarInterior interior = createInterior();
        CarExterior exterior = createExterior();

        //Assemble the vehicle
        interior.addInteriorComponents();
        exterior.addExterior();

        System.out.println("Vehicle is ready!");
    }
}
