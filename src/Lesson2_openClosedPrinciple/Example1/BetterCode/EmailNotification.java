package Lesson2_openClosedPrinciple.Example1.BetterCode;

public class EmailNotification implements Notification {
    @Override
    public void send() {
        //logic to send Email notification
        System.out.println("Sending Email Notification");
    }
}
