package PracticeSession.Strings;

public class DemoString {
    public static void main(String[] args) {
        String s1 = "Apple";
        String s2 = "apple";
        String s3 = "APPLE";
        String text = "   Java Programming Language   ";

        System.out.println(s1.length());
        System.out.println(s1.charAt(0));
        System.out.println(s1.substring(2));
        System.out.println(s1.substring(1, 3));
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s1.compareTo(s2));
        System.out.println(s3.toLowerCase());
        System.out.println(s2.toUpperCase());
        System.out.println(text.contains("Pro"));
        System.out.println(s1.startsWith("App"));
        System.out.println(s1.endsWith("le"));
        System.out.println(s1.indexOf('p'));
        System.out.println(s1.lastIndexOf('p'));
        System.out.println("".isEmpty());
        System.out.println("   ".isBlank());
        System.out.println(text.trim());
        System.out.println(s1.replace('p', 'b'));
        System.out.println(text.trim().replaceAll("Java", "Python"));
        System.out.println(s1.concat(" Pie"));
        System.out.println(s1.repeat(3));
        System.out.println(String.join("-", "2026", "12", "08"));
        System.out.println(text.trim().split(" ")[0]);
        System.out.println(String.valueOf(100));
    }
}