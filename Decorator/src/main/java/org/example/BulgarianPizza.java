package org.example;

class BulgarianPizza extends Pizza {
    public BulgarianPizza() {
        super("Болгарская пицца");
    }

    @Override
    public int getCost() {
        return 8;
    }
}