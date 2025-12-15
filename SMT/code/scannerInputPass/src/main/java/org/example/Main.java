package org.example;

import java.util.Scanner;

import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password = "secret";
        String input = "";
        while (input.equals(password) == false) {
            System.out.print("Bitte geben Sie das richtige Passwort ein!): ");
            input = scanner.nextLine();
            System.out.println("Sie haben folgendes Passwort eingegeben: " + input);
        }
        scanner.close();

    }
}