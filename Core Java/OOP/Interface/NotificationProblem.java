package OOP.Interface;

interface Notification {
    void sendNotification();
}

class Email implements Notification {
    public void sendNotification() {
        System.out.println("Notification sent using Email");
    }
}

class Sms implements Notification {
    public void sendNotification() {
        System.out.println("Notification sent using SMS");
    }
}

class WhatsApp implements Notification {
    public void sendNotification() {
        System.out.println("Notification sent using WhatsApp");
    }
}

public class NotificationProblem {
    public static void main(String[] args) {
        Notification n1 = new Email();
        Notification n2 = new Sms();
        Notification n3 = new WhatsApp();
        n1.sendNotification();
        n2.sendNotification();
        n3.sendNotification();
    }
}