package designPatterns.observer_weatherStation.subject;

import designPatterns.observer_weatherStation.observers.Observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject{

    private Float temp;
    private Float humidity;
    private Float atmPressure;
    private final List<Observer> observerList;

    public WeatherData() {
        this.observerList = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer ob) {
        observerList.add(ob);
    }

    @Override
    public void removeObserver(Observer ob) {
        observerList.remove(ob);
    }

    @Override
    public void notifyObserver() {
        System.out.println("Notifying all the display elements about the updated measurements");
        for(Observer obs: observerList) {
            obs.update(this.temp, this.humidity, this.atmPressure);
        }
    }

    // This method is called whenever the state of the subject changes, i.e.
    // the subject has got updated data
    public void measurementChanges() {
        this.notifyObserver();
    }

    // This could be a bad design for future coz the data structure is fixed...
    public void setMeasurements(Float temp, Float humidity, Float atmPressure) {
        this.temp = temp;
        this.atmPressure = atmPressure;
        this.humidity = humidity;

        this.measurementChanges();
    }
}
