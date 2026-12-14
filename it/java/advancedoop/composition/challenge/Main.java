package it.java.advancedoop.composition.challenge;

public class Main {
    public static void main(String[] args) {
        SmartKitchen smartKitchen = new SmartKitchen();

        //smartKitchen.getDishWasher().doDishes();
        //smartKitchen.getIceBox().orderFood();
        //smartKitchen.getBrewMaster().brewCofee();

        //smartKitchen.getDishWasher().setHasWorkToDo(true);
        //smartKitchen.getIceBox().setHasWorkToDo(true);
        //smartKitchen.getBrewMaster().setHasWorkToDo(true);

        smartKitchen.setKitchenState(true, false, true);
        smartKitchen.doKitchenWork();
    }
}
