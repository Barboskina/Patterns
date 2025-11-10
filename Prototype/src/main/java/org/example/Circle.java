package org.example;

public class Circle extends Shape {
    protected int radius;

    public Circle() {

    }

    public Circle(Circle circle) {
        this.radius = circle.radius;
    }

    public Circle clone() {
        return new Circle(this);
    }
}
