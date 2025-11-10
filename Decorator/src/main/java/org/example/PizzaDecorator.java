package org.example;

abstract class PizzaDecorator extends Pizza {
    protected Pizza pizza;

    public PizzaDecorator(String name, Pizza pizza) {
        super(name);
        this.pizza = pizza;
    }
}