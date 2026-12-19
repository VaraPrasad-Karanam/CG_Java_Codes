package PracticeSession.ExceptionHandling;
import java.util.*;

public class Demo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number:");
        int n1 = sc.nextInt();
        System.out.println("Enter the Second number:");
        int n2 = sc.nextInt();
        try{
            int res = n1/n2;
            System.out.println("result is :"+ res);
        }catch(ArithmeticException e){
            System.out.println("please enter valid number");
        }
        finally{
            System.out.println("always executed ");
        }
        System.out.println("remaining 1000 lines of code");
        sc.close();
    }
}
