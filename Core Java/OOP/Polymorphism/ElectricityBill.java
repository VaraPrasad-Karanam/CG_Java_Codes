package OOP.Polymorphism;

public class ElectricityBill {
    double bill;
    public void calculateBill(int units) {
        bill = units * 8;
        System.out.println("Bill Amount: " + bill);
    }
    public void calculateBill(int units, double serviceCharge) {
        calculateBill(units); 
        bill = bill + serviceCharge;
        System.out.println("Bill Amount with Service Charge: " + bill);
    }
    public void calculateBill(int units, double serviceCharge, double tax) {
        calculateBill(units, serviceCharge); 
        bill = bill + (bill * tax / 100);
        System.out.println("Final Bill with Tax: " + bill);
    }
}

class Main3 {
    public static void main(String[] args) {
        ElectricityBill e1 = new ElectricityBill();
        System.out.println("----- Method 1 -----");
        e1.calculateBill(100);
        System.out.println();
        System.out.println("----- Method 2 -----");
        e1.calculateBill(100, 50);
        System.out.println();
        System.out.println("----- Method 3 -----");
        e1.calculateBill(100, 50, 18);
    }
}