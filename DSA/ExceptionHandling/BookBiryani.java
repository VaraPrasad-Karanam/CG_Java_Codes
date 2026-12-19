package DSA.ExceptionHandling;

class InvalidSerivce extends Exception{
    public InvalidSerivce(String msg){
        super(msg);
    }
}
class Restaurant{
    public void validateDistance(int distance) throws InvalidSerivce{
        if(distance >5){
            throw new InvalidSerivce("You have to be in radius 5km");
        }else{
            System.out.println("your order is confirmed");
        }
    }
}
public class BookBiryani {
    public static void main(String[] args) {
        Restaurant s = new Restaurant();
        try{
            s.validateDistance(3);
        }catch(Exception e){
            System.out.println(e.getLocalizedMessage());
        }
    }
}
