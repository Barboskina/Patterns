package org.example;

public class WindowsButton implements Button {
    public void render() {
        System.out.println("Render Windows button");
    }

    public void onClick() {
        System.out.println("On click Windows button");
    }
}
