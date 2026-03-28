package designPatterns.observer_weatherStation.observers;

import designPatterns.observer_weatherStation.subject.WeatherData;

public class CurrentConditionsDisplay implements Observer, DisplayElement{

    private Float temperature;
    private Float humidity;

    private WeatherData weatherData;

    public CurrentConditionsDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.addObserver(this);
    }
    @Override
    public void display() {
        System.out.println("Current conditions: " + temperature
                + "F degrees and " + humidity + "% humidity");
    }

    @Override
    public void update(Float temp, Float humidity, Float atmPressure) {
        this.temperature = temp;
        this.humidity = humidity;
        display();
    }
}
