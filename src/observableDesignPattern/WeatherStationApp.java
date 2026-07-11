package observableDesignPattern;

public class WeatherStationApp {
    public static void main(String[] args) {
        System.out.println("##### State Design Pattern ####");
        //create the weather station (Observable)
        WeatherObservable weatherObservable = new WeatherStation();

        //create displays
        CurrentConditionDisplay currentConditionDisplay = new CurrentConditionDisplay(weatherObservable);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherObservable);

        System.out.println("Initial Weather update");
        weatherObservable.setWeatherReadings(80, 65, 30.4f);

        System.out.println("Second Weather update");
        weatherObservable.setWeatherReadings(82, 75, 20.2f);

        //remove forecast display
        weatherObservable.removeObserver(forecastDisplay);

        System.out.println("Third Weather update");
        weatherObservable.setWeatherReadings(78, 90, 29.2f);
    }
}
