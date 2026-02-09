package Lesson4_ListofSubsitutionPrinciple.ProblematicCode;

public class VisaCard extends CreditCard{

    @Override
    public void tapAndPay() {
        System.out.println("Visa Card Tap and Pay");
    }

    @Override
    public void onlineTransfer() {
        System.out.println("Visa Card Online Transfer");
    }

    @Override
    public void swipAndPay() {
        System.out.println("Visa Card Swipe and Pay");
    }

    @Override
    public void mandatePayments() {
        System.out.println("Visa Card Mandate Payments");
    }

     @Override
    public void upiPayment() {
    //     throw new NoSuchMethodException();
    }
}
