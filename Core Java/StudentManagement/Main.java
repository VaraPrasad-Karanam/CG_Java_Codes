package StudentManagement;
import  java.util.*;
public class Main {
    public static void main(String[] args) {
        StudentManager x = new StudentManager();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n1. Add Student\n2. View All\n3. Search\n4. Update\n5. Delete\n6. Exit");
System.out.print("Enter choice: ");
        int n = sc.nextInt();
        switch(n){
            case 1:
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // consume leftover newline

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine(); // consume leftover newline

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                Student s1 = new Student(id, name, age, course);
                x.addStudent(s1);
                break;
            case 2:
                x.viewAllStudents();
                break;
            case 3:
                System.out.print("Enter ID to search: ");
                int searchId = sc.nextInt();
                Student s3 = new Student(searchId, "", 0, "");
                x.searchStudent(s3);
                break;
            case 4:
                System.out.print("Enter ID: ");
                int id1 = sc.nextInt();
                sc.nextLine(); // consume leftover newline

                System.out.print("Enter Name: ");
                String name1 = sc.nextLine();

                System.out.print("Enter Age: ");
                int age1 = sc.nextInt();
                sc.nextLine(); // consume leftover newline

                System.out.print("Enter Course: ");
                String course1 = sc.nextLine();

                Student s4 = new Student(id1, name1, age1 ,course1);
                x.updateStudent(s4);
                break;
            case 5:
                System.out.print("Enter ID to delete: ");
                int deleteId = sc.nextInt();
                Student s5 = new Student(deleteId, "", 0, "");
                x.deleteStudent(s5);
                break;
            case 6:
                sc.close(); 
                return;
            default:
                System.out.println("Invalid choice. Please enter 1-6.");
        }
        }
    }
}
