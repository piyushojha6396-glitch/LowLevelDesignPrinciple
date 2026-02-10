package Lession5_InterfaceSegregationPrinciple.ProblematicCode;

public class Admin implements User{

    @Override
    public boolean canBuyProducts() {
        return false;
    }

    @Override
    public boolean canModifyProducts() {
        return true;
    }

    @Override
    public boolean canAddProducts() {
        return true;
    }

    @Override
    public boolean canApproveProducts() {
        return true;
    }

    @Override
    public void approveProducts() {
        System.out.println("Admin approves products");
    }
}
