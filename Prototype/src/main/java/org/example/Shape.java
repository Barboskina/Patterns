package org.example;

abstract public class Shape {
    protected int x;
    protected int y;
    protected String color;

    public Shape() {

    }

    protected Shape(Shape shape) {
        this.x = shape.x;
        this.y = shape.y;
        this.color = shape.color;
    }

    abstract public Shape clone();
}
