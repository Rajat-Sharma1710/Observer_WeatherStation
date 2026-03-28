package designPatterns.observer_weatherStation.observers;

public interface Observer {
    void update(Float temp, Float humidity, Float atmPressure);
}
