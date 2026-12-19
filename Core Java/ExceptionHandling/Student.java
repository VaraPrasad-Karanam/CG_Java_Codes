package ExceptionHandling;

public class Student  {
    int id;
    String name;
    int marks1;
    int marks2;
    int marks3;

   public Student(int id,String name,int marks1,int marks2, int marks3){
    this.id = id;
    this.name =name;
    this.marks1= marks1;
    this.marks2 = marks2;
    this.marks3 = marks3;
   }
   public  void validateMarks(){
    if(marks1<0 || marks2<0 || marks3<0 || marks1>100 || marks2 >100 || marks3>100){
        throw new InvalidMarksException ("Error: Marks should be between 0 to 100!");
    }
   }
   int total=0;
   public  void calculateTotal(){
    total = marks1+marks2+marks3;
   }
   public  double calculatePercentage(){
    return (total/300.0)*100;
   }
   public  String checkResult(){
    if(marks1<35 || marks2<35 || marks3<35){
        throw new FailException("Error:Student failed in one or more subjects");
    }else{
        return "Pass";
    }
    }
    public  void studentDetails(){
        System.out.println("------Student Details------");
        System.out.println("Id:"+id);
        System.out.println("Name:"+name);
        System.out.println("Marks: "+ marks1 + " "+ marks2 + " "+ marks3);
   }
   public void displayResult(){
        System.out.println("totol marks:"+ total);
        System.out.println("Percentage:"+ calculatePercentage());
        System.out.print("result:"+ checkResult());
   }
   public static void main(String[] args) {
    Student s = new Student(101, "Ravi", 3r0, 75, 90);
    try{
        s.studentDetails();
        s.validateMarks();
        s.checkResult();
        s.calculateTotal();
        s.calculatePercentage();
        s.displayResult();
    }catch(InvalidMarksException | FailException e){
        System.out.println(e.getLocalizedMessage());
    }
   }
}
class InvalidMarksException extends RuntimeException{
    InvalidMarksException(String msg){
        super(msg);
    }
}
class FailException extends RuntimeException{
    public FailException(String msg){
        super(msg);
    }
}
