package DSA.Collections.Set;
import java.util.*;
public class Employee {
    int id;
    String name;
    double salary;
    public Employee(int id,String name,double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    @Override
    public String toString(){
        return id + " " + name + " " + salary;
    }
    public static void main(String[] args) {
        Employee e = new Employee(101, "satya", 50000);
        HashSet<Employee> hs = new HashSet<>();
        hs.add(e);
        for(Employee emp:hs){
            System.out.println(emp);
        }

    }
}
