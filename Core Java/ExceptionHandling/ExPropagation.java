package ExceptionHandling;

public class ExPropagation {
    public static void m1(){
        System.out.println("m1 started");
        try{
            m2();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("m1 finished");
    }
    public static void m2(){
        System.out.println("m2 started");
        m3();
    }
    public static void m3(){
        System.out.println("m3 started");
        System.out.println(10/0);
    }
    public static void main(String[] args) {
        m1();
        System.out.println("main executed");
    }
}
