package org.example;

abstract public class Dialog {
    public void render() {
        Button btn = createButton();
        btn.onClick();
        btn.render();
    }

    public abstract Button createButton();
}
