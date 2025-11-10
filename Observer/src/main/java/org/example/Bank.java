package org.example;

class Bank implements IObserver {
    private final String name;
    private IObservable stock;

    public Bank(String name, IObservable obs) {
        this.name = name;
        this.stock = obs;
        stock.registerObserver(this);
    }

    public void update(Object ob) {
        StockInfo sInfo = (StockInfo) ob;

        if (sInfo.getEuro() > 40) {
            System.out.println("Банк " + this.name + " продает евро;  Курс евро: " + sInfo.getEuro());
        } else {
            System.out.println("Банк " + this.name + " покупает евро;  Курс евро: " + sInfo.getEuro());
        }
    }
}
