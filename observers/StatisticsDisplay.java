package designPatterns.observer_weatherStation.observers;

import designPatterns.observer_weatherStation.subject.WeatherData;

public class StatisticsDisplay implements Observer, DisplayElement{

    private WeatherData weatherData;

    public StatisticsDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.addObserver(this);
    }

    @Override
    public void display() {

    }

    @Override
    public void update(Float temp, Float humidity, Float atmPressure) {

    }
}
