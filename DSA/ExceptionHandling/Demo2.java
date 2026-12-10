package DSA.ExceptionHandling;

public class Demo2 {
    public static void main(String[] args) {
        
        try{
            int arr[] = new int[5];
            arr[5]=90/0;
            String s = null;
            int val = Integer.parseInt(s);
            System.out.println(s.length());
            int index = s.charAt(31);
            Object obj = "hell";
            Integer data = (Integer) obj;
            System.out.println("no errors:"+val+" "+index+" "+obj+" "+s);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array is out of bound");
        }
        catch(NumberFormatException e){
            System.out.println("can't convert string to number");
        }
        catch(NullPointerException e){
            System.out.println("can't find length of the null");
        }
        catch(ClassCastException e){
            System.out.println("don't enter denominator is zero");
        }catch(StringIndexOutOfBoundsException e){
            System.out.println("string is out of bond exception");
        }catch(Exception e){
            System.out.println("main execution");
        }
        finally{
            System.out.println("always executed ");
        }
        System.out.println("remaining 1000 lines of code");
    }
}
