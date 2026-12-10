package OOP;

class Student {

    int studentId;
    String studentName;
    String courseName;


    Student() {
        this(101, "Unknown", "Java"); // calls 3-parameter constructor
    }


    Student(int studentId, String studentName) {
        this(studentId, studentName, "Java"); // calls 3-parameter constructor
    }


    Student(int studentId, String studentName, String courseName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseName = courseName;
    }

    void displayStudentDetails() {
        System.out.println("\n----- Student Details -----");
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course Name: " + courseName);
    }
}

public class StudentRegistration {

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student(102, "Rahul");

        Student s3 = new Student(103, "Priya", "Python");

        s1.displayStudentDetails();
        s2.displayStudentDetails();
        s3.displayStudentDetails();
    }
}