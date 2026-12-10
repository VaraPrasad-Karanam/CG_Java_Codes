package PracticeSession.Strings;

public class CharCount {
    public static void main(String[] args) {
        String s = "javaEEdeve";
        s = s.toLowerCase();
        int count=0;
        char arr[] = s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='e'){
                count++;
            }
        }
        System.out.println(count);
    }
}
