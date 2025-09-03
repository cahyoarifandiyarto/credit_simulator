package id.co.bcadigital;

import id.co.bcadigital.controller.MainController;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            MainController mainController = new MainController(scanner);
            mainController.run();
        }
    }

}