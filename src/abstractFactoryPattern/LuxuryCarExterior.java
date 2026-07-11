package abstractFactoryPattern;

// Step 3: Concrete Products for Luxury Car Family
public class LuxuryCarExterior implements CarExterior{
    @Override
    public void addExterior() {
        System.out.println("Adding basic exterior for Luxury Car");
    }
}
