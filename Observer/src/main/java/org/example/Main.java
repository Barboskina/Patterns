package org.example;

public class Main {
    // наступление событие + обработчик
    // банк и брокер следят за работой биржи
    public static void main(String[] args) {
        Stock stock = new Stock();
        Bank bank = new Bank("ЮнитБанк", stock);
        Broker broker = new Broker("Иван Иваныч", stock);

        stock.market(); // значения валют изменились => оповестили наблюдателей
        broker.stopTrade(); // можем удалить наблюдателя
        stock.market();
    }
}