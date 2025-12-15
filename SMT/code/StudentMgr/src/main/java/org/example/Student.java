package org.example;

import java.util.Objects;

public class Student {
    private String firstName;
    private String lastName;
    private String email;

    public Student(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Student() {

    }

    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String newFirstName){
        firstName = newFirstName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setLastName(String newLastName){
        lastName = newLastName;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String newEmail){
        email = newEmail;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Vorname='" + firstName + '\'' +
                ", Nachname='" + lastName + '\'' +
                ", die Email='" + email + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        Student other = (Student) obj;
        if(Objects.equals(this.email, other.email)){
            return true;
        }
        else{
            return false;
        }
    }


}
