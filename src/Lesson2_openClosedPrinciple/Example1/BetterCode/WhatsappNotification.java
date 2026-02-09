package Lesson2_openClosedPrinciple.Example1.BetterCode;

public class WhatsappNotification implements Notification {

    @Override
    public void send() {
        //logic to send WhatsApp notification
        System.out.println("Sending WhatsApp Notification");
    }
}
