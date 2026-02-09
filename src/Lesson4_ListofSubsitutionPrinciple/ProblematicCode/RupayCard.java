package Lesson4_ListofSubsitutionPrinciple.ProblematicCode;

public class RupayCard extends CreditCard{

    @Override
    public void tapAndPay() {
        System.out.println("Rupay Card Tap and Pay");
    }

    @Override
    public void onlineTransfer() {
        System.out.println("Rupay Card Online Transfer");
    }

    @Override
    public void swipAndPay() {
        System.out.println("Rupay Card Swipe and Pay");
    }

    @Override
    public void mandatePayments() {
        System.out.println("Rupay Card Mandate Payments");
    }


}
