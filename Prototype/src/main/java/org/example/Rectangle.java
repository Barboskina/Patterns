package org.example;

public class Rectangle extends Shape {
    protected int width;
    protected int height;

    public Rectangle() {

    }

    public Rectangle(Rectangle rectangle) {
        this.height = rectangle.height;
        this.width = rectangle.width;
    }

    public Rectangle clone() {
        return new Rectangle(this);
    }
}
