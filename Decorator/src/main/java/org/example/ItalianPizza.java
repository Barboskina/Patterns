package org.example;

class ItalianPizza extends Pizza {
    public ItalianPizza() {
        super("Итальянская пицца");
    }

    @Override
    public int getCost() {
        return 10;
    }
}