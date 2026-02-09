package Check;

public class monkey extends Animal {
    @Override
    public void eat() {
        System.out.println("Monkey is eating bananas");
    }

    @Override
    public void sleep() {
        System.out.println("Monkey is sleeping in the trees");
    }

    @Override
    public void makeSound() {
        System.out.println("Monkey is making a chattering sound");
    }

    @Override
    public void walk() {
        System.out.println("Monkey is walking on all fours");
    }


}
