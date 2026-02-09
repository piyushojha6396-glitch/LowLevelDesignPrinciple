package Lesson4_ListofSubsitutionPrinciple.BetterCode;

public class RupayCard extends CreditCard implements upiCompatibleCreditCard {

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

    @Override
    public void upiPayment() {
        System.out.println("Rupay Card UPI Payment");
    }
}
