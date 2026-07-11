package observableDesignPattern;

public class ForecastDisplay implements WeatherObserver{

    private final WeatherObservable weatherObservable;

    public ForecastDisplay(WeatherObservable weatherObservable) {
        this.weatherObservable = weatherObservable;
        weatherObservable.addObserver(this);
    }
    @Override
    public void update() {
        System.out.println("updating weather data to some anayltics..."+weatherObservable.toString());
        display();

    }

    public void display() {
        System.out.println("forecast display");
    }
}
