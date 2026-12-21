```java
class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

// Email Notification
class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

// SMS Notification
class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

// Push Notification
class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationDemo {

    // Accepts parent class reference
    static void notifyUser(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification n;

        EmailNotification e = new EmailNotification();
        SMSNotification s = new SMSNotification();
        PushNotification p = new PushNotification();

        n = e;
        notifyUser(n, "Welcome Employee!");

        n = s;
        notifyUser(n, "Meeting at 10 AM!");

        n = p;
        notifyUser(n, "You have a new update!");
    }
}
```