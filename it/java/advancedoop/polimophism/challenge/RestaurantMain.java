package it.java.advancedoop.polimophism.challenge;

public class RestaurantMain {
    public static void main(String[] args) {
        /*Item coke = new Item("coke", "drink", 1.50);
        coke.printItem();
        coke.setSize("LARGE");
        coke.printItem();

        Item avocado = new Item("Topping", "Avocado", 1.50);
        avocado.printItem();*/

        //Burger burger = new Burger("Cheeseburger", 5.00, "MEDIUM");
        //burger.addToppings("Avocado", "Bacon", "Cheese");
        //burger.printItem();
        /*MealOrder mealOrder = new MealOrder();
        mealOrder.addBurgerToppings("Avocado", "Bacon", "Cheese");
        mealOrder.setDrinkSize("LARGE");
        mealOrder.printItemizedList();*/

        /*MealOrder mealOrder = new MealOrder("Cheeseburger", "Coke", "Fries");
        mealOrder.addBurgerToppings("LETTUCE", "CHEESE", "MAYO");
        mealOrder.setDrinkSize("SMALL");
        mealOrder.printItemizedList();*/

        MealOrder deluxeMealOrder = new MealOrder("Deluxe", "Sprite", "Onion Rings");
        deluxeMealOrder.addBurgerToppings("LETTUCE", "CHEESE", "MAYO", "BACON", "AVOCADO");
        deluxeMealOrder.setDrinkSize("LARGE");
        deluxeMealOrder.printItemizedList();
    }
}