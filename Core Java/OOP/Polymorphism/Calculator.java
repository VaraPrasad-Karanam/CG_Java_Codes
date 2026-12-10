package OOP.Polymorphism;

public class Calculator {
    int a ;
    int b;
    public Calculator(){
        System.out.println("calculator open");
    }
    public Calculator(int a, int b){
        System.out.println("2 parameter constructor");
        this.a =a ;
        this.b = b;
    }
    public void add(int a,int b){
        System.out.println("2 Integer parameter method");
        System.out.println(a+b);
    }
    public void add(int a,int b,int c){
        System.out.println("3 Integer parameter method");
        System.out.println(a+b+c);
    }
    public void add(int a ,double b){
        System.out.println("different type of parameter method");
        System.out.println(a+b);
    }
}
class Main{
    public static void main(String[]args){
        Calculator call1 = new Calculator();
        call1.add(20,40);
    }
}

