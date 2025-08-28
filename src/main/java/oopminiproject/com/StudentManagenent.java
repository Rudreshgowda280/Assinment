package oopminiproject.com;

import java.util.Scanner;

public class StudentManagenent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDatabase db = new StudentDatabase();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();  // consume newline

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = scanner.nextDouble();
                    scanner.nextLine();  // consume newline

                    Student student = new Student(id, name, course, marks);
                    db.addStudent(student);

                    break;

                case 2:
                    db.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    System.out.print("Enter new marks: ");
                    double newMarks = scanner.nextDouble();
                    scanner.nextLine(); // consume newline

                    db.updateStudent(updateId, newMarks);
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    db.deleteStudent(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        }
    }
}


// Base class Person
class Person{
    private int id;
    private String name;
    private String course;
    private double marks;

    public Person(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name);
        System.out.println("Course: " + course + ", Marks: " + marks);
    }
}

// Interface for database operations
interface DatabaseOperations {
    void addStudent(Student student);
    void updateStudent(int id, double newMarks);
    void deleteStudent(int id);
    void viewStudents();
}

// Student class extending Person
class Student extends Person {
    public Student(int id, String name, String course, double marks) {
        super(id, name, course, marks);
    }

    @Override
    public void displayInfo() {
        System.out.println("Student Details:");
        super.displayInfo();
    }

    public void calculateResult() {
        if (getMarks() >= 35)
            System.out.println("Result: Pass");
        else
            System.out.println("Result: Fail");
    }
}

// StudentDatabase class with fixed size array
class StudentDatabase implements DatabaseOperations {
    private Student[] students = new Student[100];
    private int count = 0;

    public void addStudent(Student student) {
        if (count < students.length) {
            students[count] = student;  // store student at current index
            count++;    // increase count
            System.out.println("Student added: " + student.getName());
        } else {
            System.out.println("No space to add more students!");
        }
    }

    public void updateStudent(int id, double newMarks) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                students[i].setMarks(newMarks);
                System.out.println("Marks updated for student ID " + id);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];  // shift all the element
                }
                students[count - 1] = null;  // remove duplicate at the end
                count--;    //reduce count
                System.out.println("Student deleted: ID " + id);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void viewStudents() {
        if (count == 0) {
            System.out.println("No students to display.");
            return;
        }
        for (int i = 0; i < count; i++) {
            students[i].displayInfo();  // show the student details
            students[i].calculateResult(); // show pass or fail
            System.out.println("------------------");
        }

    }
}


