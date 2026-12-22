package Wrapper;

public class Autoboxing {
    public static void main(String[] args) {
        // int a = 20;
        // Integer b = a;
        // Integer c = Integer.valueOf(a);
        // System.out.println(a+" "+b+" "+c);
        // String s = "290";
        // Integer i = Integer.valueOf(s);
        // System.out.println(i);
        // Integer j = 90;
        // String s1 = String.valueOf(j);
        // String s2 = j.toString();
        // System.out.println(s1 + " " + s2);
        // Integer i = 900;
        // Integer j = i;
        // System.out.println(i==j);
        // i = i+900;
        // System.out.println(i==j);

        //--------Unboxing------------
        Integer a = 1000;
        int b = a;
        int c= a.intValue();
        System.out.println(a==b);
        System.out.println(a==c);
    }
}
