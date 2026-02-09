package Lesson2_openClosedPrinciple.Example1.ProblematicCode;

public enum NotificationType {

    SMS,

    EMAIL,

    WHATSAPP;

    public void sendSMSNotification() {
        //logic to send SMS notification
        System.out.println("Sending SMS Notification");
    }
    public void sendEmailNotification() {
        //logic to send Email notification
        System.out.println("Sending Email Notification");
    }
    public void sendWhatsAppNotification() {
        //logic to send WhatsApp notification
        System.out.println("Sending WhatsApp Notification");
    }

}

