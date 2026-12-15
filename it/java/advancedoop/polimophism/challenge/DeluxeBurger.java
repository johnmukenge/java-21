package it.java.advancedoop.polimophism.challenge;

public class DeluxeBurger extends Burger {
    private Item delux1;
    private Item delux2;

    public DeluxeBurger(String name, double price) {
        super(name, price);
    }

    public void addToppings(String extra1, String extra2, String extra3, String extra4, String extra5) {
        super.addToppings(extra1, extra2, extra3);
        this.delux1 = extra4 != null ? new Item(extra4, "TOPPING", getExtraPrice(extra4)) : null;
        this.delux2 = extra5 != null ? new Item(extra5, "TOPPING", getExtraPrice(extra5)) : null;
    }

    @Override
    public void printItemizedList() {
        super.printItemizedList();
        if (delux1 != null) delux1.printItem();
        if (delux2 != null) delux2.printItem();
    }
    
    @Override
    public double getExtraPrice(String toppingName) {
        return (delux1 == null ? 0 : delux1.getAdjustedPrice()) + 
               (delux2 == null ? 0 : delux2.getAdjustedPrice());
    }

}