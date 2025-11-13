class Person {
    void displayDetails() {
        System.out.println("This is a Person.");
    }
}

class Student extends Person {
    void displayDetails() {
        System.out.println("This is a Student.");
    }
}

class Teacher extends Person {
    void displayDetails() {
        System.out.println("This is a Teacher.");
    }
}

public class Main {
    public static void main(String[] args) {
        Person p;

        p = new Student();  
        p.displayDetails();  

        p = new Teacher();  
        p.displayDetails();
    }
}
