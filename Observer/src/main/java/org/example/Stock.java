package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Stock implements IObservable {
    private StockInfo sInfo; // информация о торгах
    private List<IObserver> observers;

    public Stock() {
        observers = new ArrayList<>();
        sInfo = new StockInfo();
    }

    public void registerObserver(IObserver o) {
        observers.add(o);
    }

    public void removeObserver(IObserver o) {
        observers.remove(o);
    }

    public void notifyObservers() {
        for (IObserver o : observers) {
            o.update(sInfo);
        }
    }

    public void market() {
        Random rnd = new Random();
        sInfo.setUSD(rnd.nextInt(20, 40));
        sInfo.setEuro(rnd.nextInt(30, 50));
        notifyObservers();
    }
}