package ExceptionHandling;

public class ExceptionDemo {
    static String s;
    public static void main(String[] args) {
        int a = 10,b=0;
        try{
            System.out.println("it is outer try");
            System.out.println(a/b);
            System.out.println(s.length());
        }catch(Exception e){
            System.out.println(e.getMessage());
            e.printStackTrace(); 
        }finally{
            System.out.println("i am inevitable");
        }
        System.out.println("hiii");
    }
}

