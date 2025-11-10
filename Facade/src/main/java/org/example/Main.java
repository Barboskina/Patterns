package org.example;

public class Main {
    // класс-обертка, в котором мы скрываем внешнюю логику, оставляем только готовый набор действий
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        Compiler compiler = new Compiler();
        CLR clr = new CLR();

        VisualStudioFacade ide = new VisualStudioFacade(textEditor, compiler, clr);
        ide.start();
        ide.stop();
    }
}