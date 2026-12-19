package DSA.ExceptionHandling;

class InvalidAgeException extends Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}
class StudentService{
    public void validateAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("you are not eligible");
        }else{
            System.out.println("registration completed");
        }
    }
}

public class Registration {
    public static void main(String[] args) {
        StudentService s = new StudentService();
        try{
            s.validateAge(12);
        }catch(InvalidAgeException e){
            System.out.println("Registration failed :"+ e.getLocalizedMessage());
        }
        System.out.println("welcome again...");
    }
}
