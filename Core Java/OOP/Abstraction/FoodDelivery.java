package OOP.Abstraction;

public abstract class FoodDelivery {
    public abstract void foodPrepare();
    public void display(String name, String location){
        System.out.println("Your order is booked and food is preparing");
    }
    public static void main(String[] args) {
        FoodDelivery p = new PizzaRestaurant();
        p.foodPrepare();
        p.display("PizzaRestaurant", "Jntu");
        FoodDelivery br = new BiryaniRestaurant();
        br.foodPrepare();
        br.display("BiryaniRestaurant", "Kphb");
        FoodDelivery b = new Bakery();
        b.foodPrepare();
        b.display("Bakery", "Miyapur");
    }
}

class PizzaRestaurant extends FoodDelivery{
    public void foodPrepare(){
        System.out.println("Your food is preparing by PizzaRestaurant");
    }
    public void display(String name,String location){
        System.out.println("your order is prepared by:"+name+" and started from location:"+location);
    }
}

class BiryaniRestaurant extends FoodDelivery{
    public void foodPrepare(){
        System.out.println("Your food is preparing by BIryani Restaurant");
    }
    public void display(String name,String location){
        System.out.println("your order is prepared by:"+name+" and started from location:"+location);
    }
}
class Bakery extends FoodDelivery{
    public void foodPrepare(){
        System.out.println("Your food is preparing by Bakery");
    }
    public void display(String name,String location){
        System.out.println("your order is prepared by:"+name+" and started from location:"+location);
    }
}

