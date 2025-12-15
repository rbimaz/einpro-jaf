package org.example;

import org.example.api.IStudent;

import java.util.Objects;

public class Student implements IStudent {
    String firstName;
    String lastName;
    String email;
    int matriculation;

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public int getMatriculation() {
        return matriculation;
    }

    @Override
    public void setMatriculation(int matriculation) {
        this.matriculation = matriculation;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(this.getClass()!= obj.getClass()){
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
