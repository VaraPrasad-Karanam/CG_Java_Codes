package OOP.Polymorphism;

public class MovieTicket {

    double total = 0;

    // Normal Ticket
    public void bookTicket(int tickets) {
        total += tickets * 200;
        System.out.println("Total Amount: " + total);
    }

    // Premium Ticket
    public void bookTicket(int tickets, boolean isPremium) {

        if (isPremium) {
            total += tickets * 350;
        } else {
            bookTicket(tickets); // method calling
            return;
        }

        System.out.println("Total Amount: " + total);
    }

    // Premium/Normal Ticket with Discount
    public void bookTicket(int tickets, boolean isPremium, double discount) {

        if (isPremium) {
            bookTicket(tickets, true); // method calling
        } else {
            bookTicket(tickets); // method calling
        }

        total = total - (total * discount / 100);

        System.out.println("Total Amount After " + discount + "% Discount: " + total);
    }
}

class Main1 {
    public static void main(String[] args) {

        MovieTicket m1 = new MovieTicket();

        m1.bookTicket(5);

        System.out.println();

        m1.bookTicket(10, true);

        System.out.println();

        m1.bookTicket(10, true, 10);
    }
}