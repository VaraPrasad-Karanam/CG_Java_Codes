package DSA.Collections.ArrayList;

import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add("suresh");
        al.add("keerthi");
        al.add(null);
        al.add(304.74);
        al.add(true);
        System.out.println(al);
        System.out.println(al.contains("suresh"));
        System.out.println(al.get(2));
        System.out.println(al.isEmpty());
        System.out.println(al.size());
        System.out.println(al.remove(2));
        System.out.println(al.set(2,"ramesh"));

        ArrayList al2 = new ArrayList<>();
        al2.add("hi");
        al2.add(783);
        al2.add("34");
        al2.add("suresh");
        al2.add("war");

        al.add(al2);
        System.out.println(al);
        al.addAll(al2);
        System.out.println(al);
        al.removeAll(al2);
        System.out.println(al);

        al.retainAll(al2);
        System.out.println(al);

        ArrayList al3 = new ArrayList();
        for(int i=1;i<=10;i++){
            al3.add(i);
        }
        for(int i=0;i<10;i++){
            if(((Integer)al3.get(i))%2==0){
                System.out.println(al3.get(i));
            }
        }
        for(int i=0;i<10;i++){
            if(((Integer)al3.get(i))%2!=0){
                System.out.println(al3.get(i));
            }
        }
    }
}
