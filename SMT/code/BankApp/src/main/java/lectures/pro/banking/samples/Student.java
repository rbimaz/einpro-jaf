package lectures.pro.banking.samples;

public class Student {
    private String firstName;
    private String lastName;
    private int matrikeln;
    private String email;


    public Student(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Student(String firstName, String lastName, String email){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getMatrikeln() {
        return matrikeln;
    }

    public void setMatrikeln(int matrikeln) {
        this.matrikeln = matrikeln;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student otherStudent = (Student) obj;

        return matrikeln == otherStudent.matrikeln;
    }
}
