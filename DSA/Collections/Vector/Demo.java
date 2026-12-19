package DSA.Collections.Vector;
import java.util.Vector;

public class Demo{
    public static void main(String[]args){
        Vector a1 = new Vector();
        System.out.println("initial size:"+ a1.size());
        System.out.println("initial capacity:"+a1.capacity());
        a1.add(23);
        a1.add(new Integer(89));
        a1.add(null);
        System.out.println(a1);

    }
}