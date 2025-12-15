package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {


        Lecture lectureFopro = new Lecture();
        lectureFopro.setName("Fortgeschrittene Programmierung");
        lectureFopro.setDuration(32);

        Lecturer lecturer = new Lecturer();
        lecturer.setFirstName("Alexander");



        lectureFopro.setLecturer(lecturer);
        lectureFopro.setLecturer(lecturer);
        //System.out.println(lectureFopro.getLecturer().getEmail());

        Scanner scanner = new Scanner(System.in);
        String password = "secret";
        String input = "";
        while (true) {
            System.out.print("Bitte geben Ihren Nachname ein: ");
            input = scanner.nextLine();
            System.out.println("Sie haben folgendes eingeben: " + input);

            try {
                lecturer.setLastName(input);
            } catch (LecturerDataException e) {
                e.printStackTrace();
                System.out.println("Nachname zu kurz!");
            }
        }


    }
}