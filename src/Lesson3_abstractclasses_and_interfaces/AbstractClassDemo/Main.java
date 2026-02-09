package Lesson3_abstractclasses_and_interfaces.AbstractClassDemo;

public class Main {
    //Product p = new Product();

    public static void main(String[] args) {
        Product p = new Macbook();
        p.termsAndConditions();
        Product l = new LenovoLaptop();
        l.termsAndConditions();
    }

}
