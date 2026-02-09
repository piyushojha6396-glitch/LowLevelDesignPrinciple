package Lesson3_abstractclasses_and_interfaces.AbstractClassDemo;

public class Macbook extends Product{

    @Override
    public double calculateDiscount() {
        return 0.1; // 10% discount
    }

    @Override
    public void termsAndConditions() {
        System.out.println("Macbook specific terms and conditions apply.");
    }

}
