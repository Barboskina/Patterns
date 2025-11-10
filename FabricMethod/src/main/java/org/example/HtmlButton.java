package org.example;

public class HtmlButton implements Button {
    public void render() {
        System.out.println("Render Html button");
    }

    public void onClick() {
        System.out.println("On click Html button");
    }
}
