package designPatterns.observer_weatherStation.observers;

import designPatterns.observer_weatherStation.subject.WeatherData;

public class ForecastDisplay implements Observer, DisplayElement{

    private WeatherData weatherData;

    public ForecastDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.addObserver(this);
    }

    private Float temperature;
    private Float humidity;

    @Override
    public void display() {
        System.out.println("Current conditions: " + temperature
                + "F degrees and " + humidity + "% humidity");
    }

    @Override
    public void update(Float temp, Float humidity, Float atmPressure) {
        this.humidity = humidity;
        this.temperature = temp;
        display();
    }
}
