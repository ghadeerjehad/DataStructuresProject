import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {Scanner scanner = new Scanner(System.in);
        StudentDatabase database = new StudentDatabase();
        String filePath = "out/production/ICS202Project/students-details.csv";
        database.loadStudentsFromFile(filePath);
        boolean running = true;

        while (running) {
            System.out.println("Hello!\n" +
                    "Enter 'S' to search for a student\n" +
                    "'A' to add a new student\n" +
                    "'L' to show students' academic level\n" +
                    "'E' to exit");
            String userInput = scanner.nextLine().toUpperCase();

            switch (userInput) {
                case "S":
                    System.out.print("Enter student ID or Last Name or First Name sto search: ");
                    String search = scanner.nextLine();

                    Student student = database.studentByID.get(search);
                    if (student == null) {
                        student = database.searchByName(search);
                    }
                    if (student == null) {
                        student = database.searchByFirstName(search);
                    }

                    if (student != null) {
                        System.out.println("Student found: " + student);
                        System.out.println("Enter 'D' to delete, 'E' to edit, or 'R' to return to the menu.");
                        String action = scanner.nextLine().toUpperCase();
                        switch (action) {
                            case "D":
                                database.deleteStudent(student);
                                break;
                            case "E":
                                database.editStudentInfo(student, scanner);
                                break;
                            case "R":
                                break;
                        }
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case "A":
                    // Add a new student
                    System.out.println("Enter student details (ID, Last Name, First Name, DOB, Academic Level): ");
                    String studentDetails = scanner.nextLine();
                    String[] details = studentDetails.split(",");
                    if (details.length == 5) {
                        Student newStudent = new Student(details[0].trim(), details[1].trim(), details[2].trim(), details[3].trim(), details[4].trim());
                        database.addStudent(newStudent);
                        System.out.println("Student added: " + newStudent);
                    } else {
                        System.out.println("Invalid input format.");
                    }
                    break;

                case "L":
                    System.out.print("Enter academic level to print: ");
                    String academicLevel = scanner.nextLine();
                    List<Student> studentsInLevel = database.getStudentsByAcademicLevel(academicLevel);
                    if (studentsInLevel.isEmpty()) {
                        System.out.println("No students found in this academic level.");
                    } else {
                        System.out.println("Students in " + academicLevel + " level:");
                        for (Student s : studentsInLevel) {
                            System.out.println(s);
                        }
                    }
                    break;

                case "E":
                    System.out.println("Goodbye<3.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 'S', 'A', 'L', or 'E'.");
            }
        }
    }
}