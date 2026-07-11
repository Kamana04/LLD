package observableDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements WeatherObservable{
    //List of observers registered for updates
    private final List<WeatherObserver> observers;

    //Observable data
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherStation() {
        observers = new ArrayList<>();
    }
    @Override
    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
        System.out.println("Added observer: " + observer.getClass().getSimpleName());

    }

    @Override
    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
        System.out.println("Removed observer: " + observer.getClass().getSimpleName());

    }

    @Override
    public void notifyObservrs() {
        for(WeatherObserver observer : observers) {
            //notify each observer about the change in weather data(state)
            observer.update();//Observer will update its state based on the new data and respond accordingly
        }

    }

    @Override
    public void setWeatherReadings(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservrs();

    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }

    @Override
    public String toString() {
        return "WeatherStation{" +
                "observers=" + observers +
                ", temperature=" + temperature +
                ", humidity=" + humidity +
                ", pressure=" + pressure +
                '}';
    }
}
