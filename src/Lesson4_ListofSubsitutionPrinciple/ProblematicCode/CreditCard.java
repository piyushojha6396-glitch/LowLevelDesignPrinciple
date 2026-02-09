package Lesson4_ListofSubsitutionPrinciple.ProblematicCode;

public abstract class CreditCard {

    private String ccNumber;
    private String ownerName;
    private int cvv;

    public void setCcNumber(String ccNumber) {
        this.ccNumber = ccNumber;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setCvv(int cvv) {
        this.cvv = cvv;
    }

    public abstract void tapAndPay();

    public abstract void onlineTransfer();

    public abstract void swipAndPay();

    public abstract void mandatePayments();

    public abstract void upiPayment();

    public abstract void intlPayment();

    public void displayCardDetails() {
        System.out.println("CC Number: " + this.ccNumber + "\nOwner Name: " + this.ownerName);

    }
}














