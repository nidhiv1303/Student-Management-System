package MyProject;

import java.util.*;

public class Main {

    // Method to add a new student
    public static void addStudent(Scanner sc, ArrayList<Student> list) {
        sc.nextLine(); // Clear buffer

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();

        // Check duplicate roll
        for (Student s : list) {
            if (s.getRoll() == roll) {
                System.out.println("Roll number already exists!");
                return;
            }
        }

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        list.add(new Student(name, roll, age));
        System.out.println("Student added successfully!");
    }

    // Method to show all students
    public static void showStudents(ArrayList<Student> list) {
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    // Method to remove a student
    public static void removeStudent(Scanner sc, ArrayList<Student> list) {
        System.out.print("Enter roll number to remove: ");
        int roll = sc.nextInt();

        boolean removed = list.removeIf(s -> s.getRoll() == roll);

        if (removed) {
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Main program menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while (true) {
            System.out.println("\n----- Student Management System -----");
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Remove Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                sc.nextLine(); // clear invalid input
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1:
                    addStudent(sc, list);
                    break;

                case 2:
                    showStudents(list);
                    break;

                case 3:
                    removeStudent(sc, list);
                    break;

                case 4:
                    System.out.println("Thank you! Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

