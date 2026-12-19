package Strings;
import java.util.*;
public class CharFreq {
    public static void main(String[] args) {
        Map<Character,Integer> hp = new HashMap<>();
        String s = "javadev";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            hp.put(ch, hp.getOrDefault(ch, 0) + 1);
        }
        for (char c : hp.keySet()) {
            System.out.println(c+"--> "+hp.get(c));
        }
    }
    
}
