package PracticeSession.Abstraction;

interface Delivery {

    void deliver();
}

class HomeDelivery implements Delivery {

    @Override
    public void deliver() {
        System.out.println("Order will be delivered to your home.");
    }
}

class StorePickup implements Delivery {

    @Override
    public void deliver() {
        System.out.println("Please collect your order from the store.");
    }
}

class ExpressDelivery implements Delivery {

    @Override
    public void deliver() {
        System.out.println("Order will be delivered within 2 hours.");
    }
}

public class DeliveryDemo {

    public static void main(String[] args) {

        Delivery d1 = new HomeDelivery();
        d1.deliver();

        Delivery d2 = new StorePickup();
        d2.deliver();

        Delivery d3 = new ExpressDelivery();
        d3.deliver();
    }
}
