import java.util.*;
import java.io.*;
public class StudentDatabase {
    private List<Student> students;
    public Hashtable<String, Student> studentByID;
    private AVLTree studentByName;
    private AVLTreeF studentByFirstName;
//data structures to deal with each info
    public StudentDatabase() {
        students = new ArrayList<>();
        studentByID = new Hashtable<>();
        studentByName = new AVLTree();
        studentByFirstName = new AVLTreeF();
    }
//reading and modifying the csv file
    public void loadStudentsFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    Student student = new Student(data[0].trim(), data[1].trim(), data[2].trim(), data[3].trim(), data[4].trim());
                    students.add(student);
                    studentByID.put(student.getStudentID(), student);
                    studentByName.insert(student);
                    studentByFirstName.insertf(student);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //searching the student by last name:
    public Student searchByName(String lastName) {
        return studentByName.search(lastName);
    }
    //searching the student by first name:
    public Student searchByFirstName(String firstName) {
        return studentByFirstName.searchf(firstName);
    }
    //adding student:
    public void addStudent(Student student) {
        students.add(student);
        studentByID.put(student.getStudentID(), student);
        studentByName.insert(student);
        studentByFirstName.insertf(student);
    }
    //returning a student list off of a specific uni year:
    public List<Student> getStudentsByAcademicLevel(String academicLevel) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getAcademicLevel().equals(academicLevel)) {
                result.add(student);
            }
        }
        return result;
    }
    //editing student info or kept as is
    public void editStudentInfo(Student student, Scanner scanner) {
        System.out.println("Edit Student Info: ");
        System.out.print("New First Name (leave blank to keep current): ");
        String firstName = scanner.nextLine();
        if (!firstName.isEmpty()) student.setFirstName(firstName);

        System.out.print("New Last Name (leave blank to keep current): ");
        String lastName = scanner.nextLine();
        if (!lastName.isEmpty()) student.setLastName(lastName);

        System.out.print("New Date of Birth (leave blank to keep current): ");
        String dateOfBirth = scanner.nextLine();
        if (!dateOfBirth.isEmpty()) student.setDateOfBirth(dateOfBirth);

        System.out.print("New Academic Level (leave blank to keep current): ");
        String academicLevel = scanner.nextLine();
        if (!academicLevel.isEmpty()) student.setAcademicLevel(academicLevel);

        System.out.println("Student info updated: " + student);
    }
    //deleting a student off the file
    public void deleteStudent(Student student) {
        students.remove(student);
        studentByID.remove(student.getStudentID());
        studentByName.remove(student);
        studentByFirstName.removef(student);
        System.out.println("Student deleted.");
    }
}
