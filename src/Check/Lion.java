package Check;

public class Lion extends Animal {
    @Override
    public void eat() {
        System.out.println("Lion is eating meat");
    }

    @Override
    public void sleep() {
        System.out.println("Lion is sleeping in the savannah");
    }

    @Override
    public void makeSound() {
        System.out.println("Lion is roaring");
    }

    @Override
    public void walk() {
        System.out.println("Lion is walking majestically");
    }
}
