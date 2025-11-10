package org.example;

interface IObservable {
    void registerObserver(IObserver o);
    void removeObserver(IObserver o);
    void notifyObservers();
}
