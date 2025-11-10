package org.example;

public class Main {
    public static void main(String[] args) {
        WindowsDialog windowsDialog = new WindowsDialog();
        windowsDialog.render();

        WebDialog webDialog = new WebDialog();
        webDialog.render();
    }
}