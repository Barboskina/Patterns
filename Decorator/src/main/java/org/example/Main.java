package org.example;

public class Main {
    //хотим не меняя первоначальные классы добавить в пиццы новые опции
    public static void main(String[] args) {
        Pizza pizza1 = new ItalianPizza();
        pizza1 = new TomatoPizza(pizza1); // итальянская пицца с томатами
        System.out.println("Название: " + pizza1.getName());
        System.out.println("Цена: " + pizza1.getCost());

        Pizza pizza2 = new ItalianPizza();
        pizza2 = new CheesePizza(pizza2); // итальянская пицца с сыром
        System.out.println("Название: " + pizza2.getName());
        System.out.println("Цена: " + pizza2.getCost());

        Pizza pizza3 = new BulgarianPizza();
        pizza3 = new TomatoPizza(pizza3);
        pizza3 = new CheesePizza(pizza3); // болгарская пицца с томатами и сыром
        System.out.println("Название: " + pizza3.getName());
        System.out.println("Цена: " + pizza3.getCost());
    }
}