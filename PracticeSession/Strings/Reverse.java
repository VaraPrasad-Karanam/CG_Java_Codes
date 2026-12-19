package PracticeSession.Strings;

public class Reverse {
    public static void main(String[] args) {
        // String s = "Codegnan";
        // char arr[] = s.toCharArray();
        // for(int i=arr.length-1;i>=0;i--){
        //     System.out.print(arr[i]+" ");
        // }
        // String s = "Hi i am ...";
        // String arr[] = s.split(" ");
        // for(int i=arr.length-1;i>=0;i--){
        //     System.out.print(arr[i]+" ");
            
        // }
        // System.out.println(arr.length);
        // String s = "aoaoA";
        // String rev = "";
        // for(int i =0;i<s.length();i++){
        //     rev =s.charAt(i) + rev;
        // }
        // System.out.println(rev);

        // System.out.println(s.length()+"  "+rev.length());
        // if(s.equalsIgnoreCase(rev)){
        //     System.out.println("Palindrome");
        // }else{
        //     System.out.println("Not a palindrome");
        // }
        // String s = "javajavadev";
        // String word = "";
        // for(int i=0;i<s.length();i++){
        //     char ch = s.charAt(i);
        //     if(word.indexOf(ch)==-1){
        //         word+=ch;
        //     }
        // }
        // System.out.println(word);
        // s = s.replace('a','o');
        // System.out.println(s);
        // String s = "jAvA DevlopEr";
        // s = s.replaceAll("[A-Z]", ",");
        // System.out.println(s);
        // String s = "javadev";
        // char arr[] = s.toCharArray();
        // for(int i=0;i<s.length();i++){
        //     char ch = s.charAt(i);
        //     for(int j=0;i<arr.length;i++){
        //         if(ch==arr[j]){
                    
        //         }
        //     }
        // }
        // String s = "java is easy for shasank";
        // int count=0;
        // for(int i=0;i<s.length();i++){
        //     char ch = s.charAt(i);
        //     if(ch==' '){
        //         count++;
        //     }
        // }
        // System.out.println(count);
        // String arr[] = s.split(" ");
        // System.out.println(arr.length-1);

        //-----------------7----------------
        // String s = "java123@#";
        // int a=0;
        // int d=0;int sp=0;
        // for(int i=0;i<s.length();i++){
        //     char ch = s.charAt(i);
        //     if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
        //         a++;
        //     }else if(ch>='0'  && ch<='9'){
        //         d++;
        //     }else{
        //         sp++;
        //     }
        // }
        // System.out.println(a + " "+ d +" "+ sp);

        // String s = "programming";
        // char ch = 'g';
        // int count=0;
        // for(int i=0;i<s.length();i++){
        //     if(ch==s.charAt(i)){
        //         count++;
        //     }
        // }
        // System.out.println(ch + "--->"+count);

        // String s = "programming";
        // String s1 = "";
        // String s2 = "";
        // for(int i =0;i<s.length();i++){
        //     char ch = s.charAt(i);
        //     if(s1.indexOf(ch)==-1){
        //         s1 = s1+ch;
        //     }else{
        //         s2+=ch;
        //     }
        // }
        // System.out.println(s2);
        // System.out.println(s1);

        String s = "swiss";
        
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(s.indexOf(ch)==s.lastIndexOf(ch)){
                System.out.println(ch);
                break;
            }
        }
    }
}
