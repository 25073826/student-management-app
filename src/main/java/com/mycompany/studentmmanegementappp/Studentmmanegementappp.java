import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

/**
 * A simple console-based Student Management System.
 * This class handles all application logic, including the menu,
 * student data, and management operation
 */
public class Studentmanagementapp {

    private static Map<Integer, Student> students = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        // Main loop for the application menu
        do {
            displayMenu();
            choice = getChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    removeStudent();
                    break;
                case 3:
                    findStudent();
                    break;
                case 4:
                    displayAllStudents();
                    break;
                case 0:
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 4.");
            }
            System.out.println("------------------------------------------");
        } while (choice != 0);

        scanner.close();
    }

    /**
     * Displays the main menu options to the user.
     */
    private static void displayMenu() {
        System.out.println("---- Simple Student Management ----");
        System.out.println("1. Add a new student");
        System.out.println("2. Remove a student by ID");
        System.out.println("3. Find a student by ID");
        System.out.println("4. Display all students");
        System.out.println("0. Exit");
    }

    /**
     * Prompts the user for a menu choice.
     * @return The user's integer choice.
     */
    private static int getChoice() {
        try {
            System.out.print("Enter your choice: ");
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next(); // Clear the invalid input
            return -1; // Return -1 for an invalid choice
        } finally {
            scanner.nextLine(); // Consume the rest of the line
        }
    }

    /**
     * Adds a new student by prompting for ID, name, age, and grade.
     */
    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter student grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        students.put(id, new Student(id, name, age, grade));
        System.out.println("Student added successfully!");
    }

    /**
     * Removes a student from the map by their ID.
     */
    private static void removeStudent() {
        System.out.print("Enter the ID of the student to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (students.remove(id) != null) {
            System.out.println("Student with ID " + id + " removed.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    /**
     * Finds and displays a student's details by their ID.
     */
    private static void findStudent() {
        System.out.print("Enter the ID of the student to find: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = students.get(id);
        if (student != null) {
            System.out.println("Student found: " + student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    /**
     * Displays details for all students currently in the system.
     */
    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
        } else {
            System.out.println("--- All Students ---");
            for (Student student : students.values()) {
                System.out.println(student);
            }
        }
    }
}

/**
 * A simple data class to represent a Student.
 * It contains a constructor and a toString method.
 */
class Student {
    private final int id;
    private final String name;
    private final int age;
    private final double grade;

    public Student(int id, String name, int age, double grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    @Override
    public String toString(){
      return String.format("iD:%d,Name:%s,Age:%d,grade:%2f",id,name,age,grade);
    }
  }

