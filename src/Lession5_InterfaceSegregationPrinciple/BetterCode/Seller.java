package Lession5_InterfaceSegregationPrinciple.BetterCode;

public class Seller implements ICanModify, ICanBuy, ICanSell{
    @Override
    public void sell() {
        System.out.println("Selling products...");
    }
    @Override
    public void modify() {
        System.out.println("Modifying products...");
    }
    @Override
    public void buy() {
        System.out.println("Buying products...");
    }


}
