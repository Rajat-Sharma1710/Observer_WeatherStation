package designPatterns.observer_weatherStation.subject;

import designPatterns.observer_weatherStation.observers.Observer;

public interface Subject {
    void addObserver(Observer ob);

    void removeObserver(Observer ob);

    void notifyObserver();
}
