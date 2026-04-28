//student info class:
public class Student {
    String studentID;
    String lastName;
    String firstName;
    String dateOfBirth;
    String academicLevel;

    public Student(String studentID, String lastName, String firstName, String dateOfBirth, String academicLevel) {
        this.studentID = studentID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.dateOfBirth = dateOfBirth;
        this.academicLevel = academicLevel;
    }

    public String getStudentID() {
        return studentID;
    }
    public void setStudentID(String studentID) {
        this.studentID = studentID;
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

    public String getAcademicLevel() {
        return academicLevel;
    }
    public void setAcademicLevel(String academicLevel) {
        this.academicLevel = academicLevel;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }



}

