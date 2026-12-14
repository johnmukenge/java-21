package it.java.advancedoop.composition.challenge;

public class SmartKitchen {

    private CofeeMaker brewMaster;
    private Refrigerator iceBox;
    private Dishwasher dishWasher;

    public SmartKitchen() {
        this.brewMaster = new CofeeMaker();
        this.iceBox = new Refrigerator();
        this.dishWasher = new Dishwasher();
    }

    public CofeeMaker getBrewMaster() {
        return brewMaster;
    }

    public Refrigerator getIceBox() {
        return iceBox;
    }

    public Dishwasher getDishWasher() {
        return dishWasher;
    }

    public void setKitchenState(boolean cofeeFlag, boolean iceBoxFlag, boolean dishWasherFlag) {
        brewMaster.setHasWorkToDo(cofeeFlag);
        iceBox.setHasWorkToDo(iceBoxFlag);
        dishWasher.setHasWorkToDo(dishWasherFlag);
    }

    public void doKitchenWork() {
        brewMaster.brewCofee();
        iceBox.orderFood();
        dishWasher.doDishes();
    }
    
}

class CofeeMaker {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void brewCofee() {
        if (hasWorkToDo) {
            System.out.println("Brewing coffee...");
            hasWorkToDo = false;
        }
    }
}

class Refrigerator {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void orderFood() {
        if (hasWorkToDo) {
            System.out.println("Ordering food...");
            hasWorkToDo = false;
        }
    }
}

class Dishwasher {
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void doDishes() {
        if (hasWorkToDo) {
            System.out.println("Washing dishes...");
            hasWorkToDo = false;
        }
    }
}
