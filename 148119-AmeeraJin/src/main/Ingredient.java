package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Ingredient {
    private String ingredientID;
    private String recipeID;
    private String name;
    private String quantity;

    public Ingredient(String ingredientID, String recipeID, String name, String quantity) {
        this.ingredientID = ingredientID;
        this.recipeID = recipeID;
        this.name = name;
        this.quantity = quantity;
    }

    public static ArrayList<Ingredient> addIngredients(Scanner scanner, String recipeID) {
        ArrayList<Ingredient> ingredients = new ArrayList<>();

        System.out.print("How many ingredients do you want to add? ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for Ingredient " + (i + 1) + ":");

            System.out.print("Ingredient ID: ");
            String ingredientID = scanner.nextLine();

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Quantity: ");
            String quantity = scanner.nextLine();

            ingredients.add(new Ingredient(ingredientID, recipeID, name, quantity));
        }

        System.out.println("Ingredients added successfully!");
        return ingredients;
    }

    public static void listIngredients(ArrayList<Ingredient> ingredients) {
        System.out.println("\n Ingredients List ");
        for (Ingredient ing : ingredients) {
            System.out.println("ID: " + ing.ingredientID + ", Name: " + ing.name + ", Quantity: " + ing.quantity);
        }
    }
}
