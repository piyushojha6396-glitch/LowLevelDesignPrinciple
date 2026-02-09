package Lesson3_abstractclasses_and_interfaces.AbstractClassDemo;

public class LenovoLaptop extends Product {
    @Override
    public double calculateDiscount() {
        return 0.15; // 15% discount
    }

    @Override
    public void termsAndConditions() {
        System.out.println("Lenovo Laptop specific terms and conditions apply.");
    }

}
