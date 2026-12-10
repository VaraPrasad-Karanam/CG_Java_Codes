package DSA.interfaces;

interface Print{
    void printing();
}

interface Scan{
    void scanning();
}
interface Fax{
    void sendMessage();
}
public class SmartMachine implements  Print,Scan,Fax{
    public void sendMessage(){
        System.out.println("fax sends message");
    }
    public void scanning(){
        System.out.println("scanning completed...");
    }
    public void printing(){
        System.out.println("printing the file information");
    }
    public static void main(String[] args) {
        SmartMachine s = new SmartMachine();
        s.sendMessage();
        s.scanning();
        s.printing();
    }
}

