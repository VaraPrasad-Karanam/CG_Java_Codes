package ExceptionHandling;

import java.util.Scanner;

public class ThrowEx {
    public static void main(String[] args) {
        int bal = 1000;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter withdraw amount:");
        int amt = sc.nextInt();
        try{
            if(amt>bal){
                throw new Exception("nee dagara dabbulu levu");
            }else{
            bal = bal-amt;
            System.out.println("remaining bal:"+bal);
            }
        }catch(Exception e){
            System.out.println(e.getLocalizedMessage());
        }
        System.out.println("program finished");
    }
}
