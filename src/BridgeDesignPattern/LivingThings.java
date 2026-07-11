package BridgeDesignPattern;

public abstract class LivingThings {
    BreathingProcess breathingProcess;

    public LivingThings(BreathingProcess breathingProcess) {
        this.breathingProcess = breathingProcess;
    }

    abstract public void breathe();
}
