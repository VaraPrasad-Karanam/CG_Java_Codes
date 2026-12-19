package DSA.Collections.ArrayList;

import java.util.ArrayList;
import java.util.ListIterator;

public class GenDemo {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        al.add("keerthi");
        al.add("suresh");
        al.add("bahubali");
        al.add("devasena");
        al.add("ballala");
        al.add("kattapa");
        al.add("rajamatha");
        System.out.println(al);
        for(String s:al){
            System.out.println(s);
        }
        ListIterator<String> ltr = al.listIterator();
        while(ltr.hasNext()){
            if(ltr.next().contains("kattapa")){
                ltr.set("shivagami");
            }
        }
        System.out.println("-------------------------------");
        for(String str:al){
            System.out.println(str);
        }
    }
}
