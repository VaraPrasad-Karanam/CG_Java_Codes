package DSA.Abstraction;

abstract class Patient{
    String name;
    int age;
    double bill;
    Patient(String name, int age, double bill){
        this.name = name;
        this.age = age;
        this.bill = bill;
    }
    void calculateBill(){
        System.out.println("your total bill is:");
    }
    void display(){
        System.out.println("patient details :"+ name+ age);
    }
}
class Inpatient extends Patient{
    Inpatient(String name, int age, double bill){
        super(name, age, bill);
    }
    void calculateBill(){
        System.out.println("your total bill is:"+ bill);
    }
}
class Outpatient extends Patient{
    Outpatient(String name,int age, double bill){
        super(name, age, bill);
    }
    void calculateBill(){
        System.out.println("your total bill is:"+ bill);
    }
}
public class Hospital {
    public static void main(String[]args){
        Patient p = new Inpatient("yosuf",23,100000);
        p.calculateBill();
        p.display();
        Patient p2= new Outpatient("pathan",24,34545);
        p2.calculateBill();
        p2.display();
    }
}
