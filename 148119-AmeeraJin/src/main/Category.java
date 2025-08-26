package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Category {
    private String categoryID;
    private String categoryName;

    public Category(String categoryID, String categoryName) {
        this.categoryID = categoryID;
        this.categoryName = categoryName;
    }

    public String getCategoryID() { return categoryID; }

    public static ArrayList<Category> addCategories(Scanner scanner) {
        ArrayList<Category> categories = new ArrayList<>();

        System.out.print("Enter number of categories to add: ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.println("Enter details for Category #" + (i + 1));
            System.out.print("Category ID: ");
            String id = scanner.nextLine();
            System.out.print("Category Name: ");
            String name = scanner.nextLine();
            categories.add(new Category(id, name));
        }

        return categories;
    }

    public static void listCategories(ArrayList<Category> categories) {
        System.out.println("\n--- Categories ---");
        for (Category c : categories) {
            System.out.println("ID: " + c.categoryID + ", Name: " + c.categoryName);
        }
    }
}
