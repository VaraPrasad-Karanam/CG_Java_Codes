package PracticeSession.Inheritance;

class Staff{
    String name;
    int age;

    Staff(String name, int age){
        this.name = name;
        this.age = age;
    }
    void details(){
        System.out.println("Name: "+ name);
        System.out.println("age :"+ age);
    }
}
class Doctor extends Staff{
    Doctor(String name,int age){
        super(name, age);
    }
    void specilization(String spec){
        System.out.println("My specilization is:"+ spec);
    }
    void details(){
        System.out.println("Doctor Name:"+name);
        System.out.println("Doctor age:"+age);
    }
}
class Nurse extends Staff{
    Nurse(String name,int age){
        super(name, age);
    }
     void details(){
        System.out.println("Nurse Name: "+ name);
        System.out.println("Nurse age :"+ age);
    }
    void shift(String shifts){
        System.out.println("my shift is :"+ shifts);
    }
}
public class HospitalDemo {
    public static void main(String[] args) {
        Doctor d = new Doctor("hari",23);
        d.details();
        d.specilization("general surgeon");
        Nurse n = new Nurse("raju",24);
        n.details();
        n.shift("Morning"); 
    }
}
