package PracticeSession.Polymorphism;

class Notification {

    public void sendNotification() {
        System.out.println("Sending Notification");
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification() {
        System.out.println("Sending Email Notification");
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification() {
        System.out.println("Sending SMS Notification");
    }
}

class WhatsAppNotification extends Notification {

    @Override
    public void sendNotification() {
        System.out.println("Sending WhatsApp Notification");
    }
}

public class NotificationDemo {

    public static void main(String[] args) {

        Notification n1 = new EmailNotification();
        n1.sendNotification();

        Notification n2 = new SMSNotification();
        n2.sendNotification();

        Notification n3 = new WhatsAppNotification();
        n3.sendNotification();
    }
}
