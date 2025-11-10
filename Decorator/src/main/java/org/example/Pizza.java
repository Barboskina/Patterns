package org.example;

abstract class Pizza {
    protected String name;

    public Pizza(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int getCost();
}
