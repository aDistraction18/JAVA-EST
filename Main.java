// Abstract parent class
abstract class Person {
    protected String name;
    protected int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method (must be overridden by subclasses)
    abstract void displayDetails();
}

// Derived class 1: Student
class Student extends Person {
    private int rollNumber;

    public Student(String name, int age, int rollNumber) {
        super(name, age);
        this.rollNumber = rollNumber;
    }

    // Overriding abstract method
    @Override
    void displayDetails() {
        System.out.println("=== Student Details ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
    }
}

// Derived class 2: Teacher
class Teacher extends Person {
    private String subjectCode;

    public Teacher(String name, int age, String subjectCode) {
        super(name, age);
        this.subjectCode = subjectCode;
    }

    // Overriding abstract method
    @Override
    void displayDetails() {
        System.out.println("=== Teacher Details ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject Code: " + subjectCode);
    }
}

// Main class
public class PolymorphismDemo {
    public static void main(String[] args) {
        // Reference of type Person
        Person personRef;

        // Assigning to Student object
        personRef = new Student("Rahul", 20, 101);
        personRef.displayDetails();  // Runtime polymorphism

        System.out.println();

        // Assigning to Teacher object
        personRef = new Teacher("Richard", 35, "CS101");
        personRef.displayDetails();  // Runtime polymorphism
    }
}
