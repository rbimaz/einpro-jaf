package org.example;

import org.example.api.IStudent;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        String firstName1 ="Valerie";
        String lastname1 = "Haller";
        String email1 = "mail@mail.de";

        String firstName2 ="Valerie";
        String lastname2 = "Müller";
        String email2 = "mail@mail.de";

        String firstName3 ="Johann";
        String lastname3 = "Huber";
        String email3 = "mail@mail.de";

        ArrayList<IStudent> studentList = new ArrayList<>();
        Student student1 = new Student();
        student1.setFirstName(firstName1);
        student1.setLastName(lastname1);
        student1.setEmail(email1);

        IStudent student2 = new Student();
        student2.setFirstName(firstName2);
        student2.setLastName(lastname2);
        student2.setEmail(email2);

        IStudent studentx = new Student();
        studentx.setFirstName(firstName2);
        studentx.setLastName(lastname2);
        studentx.setEmail(email2);


        IStudent student3 = new Student();
        student3.setFirstName(firstName3);
        student3.setLastName(lastname3);
        student3.setEmail(email3);

        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);

        System.out.println("Anazhl der Elemente in der Liste= "+ studentList.size());
        studentList.remove(student1);
        System.out.println("Anazhl der Elemente in der Liste= "+ studentList.size());

        if(studentList.contains(student2)){
            System.out.println("Elememt ist in der Liste enthalten");
        }
        else{
            System.out.println("Element i9st nicht in der Liste enthalten");
        }

        if(studentList.contains(studentx)){
            System.out.println("Studentx ist in der Liste enthalten");
        }
        else{
            studentList.add(studentx);
            System.out.println("studentx i9st nicht in der Liste enthalten");
        }

        ArrayList<IStudent> result = new ArrayList<>();
        for (IStudent currentStudent:studentList) {
            if(currentStudent.getFirstName().equals("Valerie")){
                result.add(currentStudent);
            }
        }

    }
}