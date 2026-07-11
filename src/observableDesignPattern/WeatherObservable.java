package observableDesignPattern;

public interface WeatherObservable {

    void addObserver(WeatherObserver observer);
    void removeObserver(WeatherObserver observer);
    void notifyObservrs();
    void setWeatherReadings(float temperature, float humidity, float pressure);
}
