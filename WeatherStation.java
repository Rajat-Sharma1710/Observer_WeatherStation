package designPatterns.observer_weatherStation;

import designPatterns.observer_weatherStation.observers.CurrentConditionsDisplay;
import designPatterns.observer_weatherStation.observers.ForecastDisplay;
import designPatterns.observer_weatherStation.observers.StatisticsDisplay;
import designPatterns.observer_weatherStation.subject.WeatherData;

public class WeatherStation {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        weatherData.setMeasurements(80.00f, 65f, 30.4f);
        weatherData.setMeasurements(78f, 90f, 29.f);

    }
}
