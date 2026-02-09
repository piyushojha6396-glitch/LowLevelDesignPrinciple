package Lesson2_openClosedPrinciple.Example1.BetterCode;

public class PushNotification implements Notification{

    @Override
    public void send() {
        //logic to send Push notification
        System.out.println("Sending Push Notification");
    }
}
