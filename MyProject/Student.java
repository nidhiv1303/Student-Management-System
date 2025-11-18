package MyProject;

public class Student {

    private String name;
    private int roll;
    private int age;

    // Constructor
    public Student(String name, int roll, int age) {
        this.name = name;
        this.roll = roll;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRoll() {
        return roll;
    }

    public int getAge() {
        return age;
    }

    // Display student info
    @Override
    public String toString() {
        return "Name: " + name + " | Roll: " + roll + " | Age: " + age;
    }
}

