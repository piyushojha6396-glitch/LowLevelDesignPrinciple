package Lesson2_openClosedPrinciple.Example1.BetterCode;

public class SmsNotification implements Notification {

    @Override
    public void send() {
        //logic to send SMS notification
        System.out.println("Sending SMS Notification");
    }

}
