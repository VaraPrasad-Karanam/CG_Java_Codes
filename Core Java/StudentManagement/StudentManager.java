package StudentManagement;

import java.util.*;

public class StudentManager {
    List<Student> students = new ArrayList<>();
    
    public void addStudent(Student s){
    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).getId() == s.getId()) {
            System.out.println("Student already exists");
            return;
        }
    }
        students.add(s);
    }
    public void viewAllStudents(){
        if(students.isEmpty()){
            System.out.println("No students found");
        }for(int i=0;i<students.size();i++){

            System.out.println(students.get(i));
        }
    }
    public void searchStudent(Student s){
        boolean found = false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==s.getId()){
                found = true;
                System.out.println(students.get(i));
            }   
        }
        if(!found){
            System.out.println("student not exists");}
    }
    public void updateStudent(Student s){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==s.getId()){
            students.set(i, s);
            return;
            }
        }
        System.out.println("Student not found");
    }
    public void deleteStudent(Student s){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getId()==s.getId()){
            students.remove(i);
            return;
            }
        }
        System.out.println("student not found");
    }
}
