package Strings;

public class Demo {
    public static void main(String[] args) {
        String s1 = "java";
        String s2 = "java";
        System.out.println(s1);
        s1.concat("dev"); // new object created and stored in heap
        System.out.println(s1);
        System.out.println(s1==s2);
        s1=s1+"developer";
        s2 =s2+"developer";
        System.out.println(s1==s2);
        String s3 = "java"+"developer";
        
    }
}
