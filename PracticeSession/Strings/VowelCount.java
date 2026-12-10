package PracticeSession.Strings;

public class VowelCount {
    public static void main(String[] args) {
        String s = "javadev";
        char arr[] = s.toCharArray();
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='a' || arr[i]=='e'|| arr[i]=='i' || arr[i]=='o'|| arr[i]=='u'){
                System.out.print(arr[i]+ "  ");
                count++;
            }
        }
        System.out.println();
        System.out.println(count);
    }
}
