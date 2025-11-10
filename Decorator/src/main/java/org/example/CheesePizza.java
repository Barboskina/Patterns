package org.example;

class CheesePizza extends PizzaDecorator {
    public CheesePizza(Pizza pizza) {
        super(pizza.getName() + ", с сыром", pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 5;
    }
}