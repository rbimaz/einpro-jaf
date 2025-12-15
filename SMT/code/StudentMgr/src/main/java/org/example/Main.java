package org.example;

public class Main {
    public static void main(String[] args) {
        /*String firstName ="Hans";
        String lastName ="Müller";
        String email ="hans.mueller@gmail.com";

      Student studentMueller = new Student(firstName, lastName, email);
      Student studetMueller2 = new Student(firstName, lastName, email);
      if(studentMueller.equals(studetMueller2)){
          System.out.println("Die 2 Instanzen sind gleich");
      }
      else{
          System.out.println("Die 2 Instanzen sind NICHT gleich");
      }
      Student mueller3 = null;
      if(studentMueller.equals(mueller3)){
          System.out.println("die 2 sind auch hier gleich");

      }
      else {
          System.out.println("die 2 sind HIER NICHT GLEICH");
      }*/
        String firstName ="Hans";
        String lastName ="Müller";
        String email ="hans.mueller@gmail.com";
        String email2 ="hans.mueller2@gmail.com";
        Student studentMueller = new Student(firstName, lastName, null);
        Student studentMueller2 = new Student(firstName, lastName, email2);
        Student studentMueller3 = new Student(firstName, lastName, null);

      if(studentMueller.equals(studentMueller2)){
          System.out.println("Dürfen wir Äpfel und Birnen vergleichen?");
      }
      else{
          System.out.println("beide Objekte sind ungleich!");
      }





    }
}