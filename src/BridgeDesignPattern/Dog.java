package BridgeDesignPattern;

public class Dog extends LivingThings{

    public Dog(BreathingProcess breathingProcess) {
        super(breathingProcess);
    }
    @Override
    public void breathe() {
        System.out.println("Dog is breathing");
        breathingProcess.breathe();

    }
}
