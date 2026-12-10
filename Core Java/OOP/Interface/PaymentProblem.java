package OOP.Interface;

interface Payment{
    void payment();
}
class CreditCard implements Payment{
    public void payment(){
        System.out.println("paid using credit card");
    }
}
class Upi implements Payment{
    public void payment(){
        System.out.println("paid using UPi");
    }
}
class NetBanking implements Payment{
    public void payment(){
        System.out.println("paid using NetBanking");
    }
}

public class  PaymentProblem{
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        Payment p2 = new Upi();
        Payment p3 = new NetBanking();
        p1.payment();
        p2.payment();
        p3.payment();
    }
}
