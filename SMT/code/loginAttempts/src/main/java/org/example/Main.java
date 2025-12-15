package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String password ="secret";
        for (int i =0; i< 5; i++){
            System.out.println("Geben Sie das Passwort ein:");
            String input = scanner.nextLine();
            if(input.equals(password)){
                System.out.println("WIllkommen!....");
                break;
            }
            if(i == 4){
                System.out.println("Fehler!");
            }
        }

    }
}