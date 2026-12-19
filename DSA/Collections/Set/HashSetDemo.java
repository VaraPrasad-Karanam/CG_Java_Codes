package DSA.Collections.Set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        // HashSet<Integer> hs = new HashSet();
        // LinkedHashSet<Integer> hs = new LinkedHashSet<>();
        // for(int i=0;i<=10;i++){
        //     hs.add(i);
        // }
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=0;i<=10;i++){
            al.add(i*2);
        }
        //HashSet<Integer> hs = new HashSet<>(al);
        LinkedHashSet<Integer> hs = new LinkedHashSet<>(al);
        hs.add(6);
        hs.add(-2);
        hs.add(-7);
        hs.add(5);
        hs.add(0);
        System.out.println(hs);
        System.out.println("Size:"+hs.size());
        System.out.println(hs.remove(6));
        System.out.println("after remove:"+hs.size());
    }
}
