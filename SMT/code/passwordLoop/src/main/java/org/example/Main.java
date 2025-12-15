package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String input ="";
        String pass ="secret";
        while (input.equals(pass) == false){
            System.out.println("Geben Sie das Passwort ein:");
            input = scanner.nextLine();
        }
        System.out.println("Willkommen!");
    }
}