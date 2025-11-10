package org.example;

class Broker implements IObserver {
    private final String name;
    private IObservable stock;

    public Broker(String name, IObservable obs) {
        this.name = name;
        this.stock = obs;
        stock.registerObserver(this);
    }

    public void update(Object ob) {
        StockInfo sInfo = (StockInfo) ob;

        if (sInfo.getUSD() > 30) {
            System.out.println("Брокер " + this.name + " продает доллары;  Курс доллара: " + sInfo.getUSD());
        } else {
            System.out.println("Брокер " + this.name + " покупает доллары;  Курс доллара: " + sInfo.getUSD());
        }
    }

    public void stopTrade() {
        if (stock != null) {
            stock.removeObserver(this);
            stock = null;
        }
    }
}
