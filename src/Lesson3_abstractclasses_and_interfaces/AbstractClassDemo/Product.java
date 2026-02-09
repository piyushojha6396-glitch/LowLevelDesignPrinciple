package Lesson3_abstractclasses_and_interfaces.AbstractClassDemo;

public abstract class  Product {

    // Abstract method (does not have a body)
    public abstract double calculateDiscount();

    public void termsAndConditions() {
        System.out.println("Standard terms and conditions apply.");
    }
}
