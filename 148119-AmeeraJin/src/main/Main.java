package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Register
        System.out.println("=== Register User ===");
        User user = User.register(scanner);
        Person personRef = user;
        personRef.displayInfo();

        // 2. Login
        System.out.println("\n=== Login ===");
        System.out.print("Enter email: ");
        String loginEmail = scanner.nextLine();
        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();
        if (!user.login(loginEmail, loginPassword)) {
            System.out.println("Login failed. Exiting program.");
            return;
        }
        System.out.println("Login successful!\n");

        // 3. Categories
        System.out.println("\n=== Add Categories ===");
        ArrayList<Category> categories = Category.addCategories(scanner);
        String chosenCategoryID = "";
        if (!categories.isEmpty()) {
            chosenCategoryID = categories.get(0).getCategoryID();
        }

        // 4. Ingredients first
        System.out.println("\n=== Add Ingredients ===");
        System.out.print("Enter Recipe ID (for ingredients): ");
        String recipeID = scanner.nextLine();
        ArrayList<Ingredient> ingredients = Ingredient.addIngredients(scanner, recipeID);

        // 5. Recipe after ingredients
        System.out.println("\n=== Create Recipe ===");
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Description: ");
        String description = scanner.nextLine();
        System.out.print("Enter Instructions: ");
        String instructions = scanner.nextLine();
        Recipe recipe = new Recipe(recipeID, title, description, instructions, chosenCategoryID);

        // Show details
        recipe.viewRecipe(true);
        Ingredient.listIngredients(ingredients);
        Category.listCategories(categories);

        // 6. Single rating out of 5 (no "how many" question)
        Rating rating = Rating.addRating(scanner, user.getUserID(), recipe.getRecipeID());
        Rating.viewRating(rating);
    }
}
