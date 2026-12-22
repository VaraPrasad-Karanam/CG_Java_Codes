package Collections.List;

import java.util.*;

public class ListDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        System.out.println(list.size());// size
        list.add(344);
        list.add(50);
        list.add(70);
        list.add(344);
        list.add(65);
        list.add(null);
        System.out.println(list.size());
        System.out.println(list);
        System.out.println(list.get(4));
        list.set(3,90);
        System.out.println(list);
        System.out.println(list.isEmpty());
        System.out.println(list.contains(90));
        List<Integer> list2 = new ArrayList<>();
        System.out.println(list2);
        list2.addAll(list);
        list2.add(900);
        System.out.println(list2);
        //list.remove(0); //using index
        System.out.println(list);
        System.out.println(list.containsAll(list2));
        System.out.println(list.retainAll(list2));
        // Object arr[] = list.toArray();
        // Integer arr1[] = new Integer[arr.length];
        // for (int i = 0; i < arr.length; i++) {
        //     arr[i] = (Integer) arr[i];
        // }
        
    }
}
