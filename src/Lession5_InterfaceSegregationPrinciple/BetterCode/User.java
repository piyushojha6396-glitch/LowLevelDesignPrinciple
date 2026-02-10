package Lession5_InterfaceSegregationPrinciple.BetterCode;

public class User implements ICanBuy {
    @Override
    public void buy() {
        System.out.println("Buying products...");
    }
}
