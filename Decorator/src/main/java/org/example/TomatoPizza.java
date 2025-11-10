package org.example;

class TomatoPizza extends PizzaDecorator {
    public TomatoPizza(Pizza pizza) {
        super(pizza.getName() + ", с томатами", pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 3;
    }
}