package Lesson4_ListofSubsitutionPrinciple.BetterCode;

public class VisaCard extends CreditCard implements InternationalPaymentCompatibleCreditCard {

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
    public void internationalPayment() {
        System.out.println("Visa Card International Payment");
    }
}
