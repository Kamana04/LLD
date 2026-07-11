package abstractFactoryPattern;

// Step 2: Concrete Products for Economy Car Family
public class EconomyCarExterior implements CarExterior{
    @Override
    public void addExterior() {
        System.out.println("Adding basic exterior for Economy Car");
    }
}
