package org.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();

        Circle circle = new Circle();
        circle.radius = 10;
        circle.x = 10;
        circle.y = 10;
        shapes.add(circle);

        Circle anotherCircle = circle.clone();
        shapes.add(anotherCircle);

        Rectangle rectangle = new Rectangle();
        rectangle.width = 10;
        rectangle.height = 10;
        shapes.add(rectangle);

        Rectangle anotherRectangle = rectangle.clone();
        shapes.add(anotherRectangle);

        for (Shape s : shapes) {
            System.out.println(s.toString());
        }
    }
}