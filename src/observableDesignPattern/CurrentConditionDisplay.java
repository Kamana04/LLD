package observableDesignPattern;

public class CurrentConditionDisplay implements WeatherObserver{

    private final WeatherObservable weatherObservable;

    public CurrentConditionDisplay(WeatherObservable weatherObservable) {
        this.weatherObservable = weatherObservable;
        weatherObservable.addObserver(this);
    }
    @Override
    public void update() {
        System.out.println("Saving weather data...");
        display();

    }

    public void display() {
        System.out.println("Current Weather Conditions: "+weatherObservable.toString());
    }
}
