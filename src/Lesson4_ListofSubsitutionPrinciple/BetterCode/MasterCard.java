package Lesson4_ListofSubsitutionPrinciple.BetterCode;

public class MasterCard extends CreditCard implements  InternationalPaymentCompatibleCreditCard{
    @Override
    public void tapAndPay() {
        System.out.println("MasterCard Tap and Pay");
    }

    @Override
    public void onlineTransfer() {
        System.out.println("MasterCard Online Transfer");
    }

    @Override
    public void swipAndPay() {
        System.out.println("MasterCard Swipe and Pay");
    }

    @Override
    public void mandatePayments() {
        System.out.println("MasterCard Mandate Payments");
    }

    @Override
    public void internationalPayment() {
        System.out.println("MasterCard International Payment");
    }

}
