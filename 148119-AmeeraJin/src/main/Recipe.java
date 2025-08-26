package main;

import java.util.Scanner;

public class Recipe {
    private String recipeID;
    private String title;
    private String description;
    private String instructions;
    private String categoryID;

    public Recipe(String recipeID, String title, String description, String instructions, String categoryID) {
        this.recipeID = recipeID;
        this.title = title;
        this.description = description;
        this.instructions = instructions;
        this.categoryID = categoryID;
    }

    public String getRecipeID() { return recipeID; }
    public String getCategoryID() { return categoryID; }
    public void setCategoryID(String categoryID) { this.categoryID = categoryID; }

   
    public static Recipe createRecipe(Scanner scanner) {
        System.out.print("Enter Recipe ID: ");
        String recipeID = scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Instructions: ");
        String instructions = scanner.nextLine();

        System.out.print("Enter Category ID: ");
        String categoryID = scanner.nextLine();

        return new Recipe(recipeID, title, description, instructions, categoryID);
    }

    public void viewRecipe() {
        System.out.println("\n--- Recipe Details ---");
        System.out.println("ID: " + recipeID);
        System.out.println("Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Instructions: " + instructions);
        System.out.println("Category ID: " + categoryID);
    }

    public void viewRecipe(boolean showHeader) {
        if (showHeader) {
            System.out.println("\n===== RECIPE =====");
        }
        viewRecipe();
    }
}
