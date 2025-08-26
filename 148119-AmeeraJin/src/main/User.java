package main;

import java.util.Scanner;

public class User extends Person {
    private String userID;
    private String password;

    public User(String name, String userID, String email, String password) {
        super(name, email);
        this.userID = userID;
        this.password = password;
    }

    @Override
    public void displayInfo() {
        System.out.println("User ID: " + userID + ", Name: " + name + ", Email: " + email);
    }

    // ✅ getter for userID
    public String getUserID() {
        return userID;
    }

    public static User register(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your user ID: ");
        String userID = scanner.nextLine();

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        System.out.println("User registered successfully!\n");
        return new User(name, userID, email, password);
    }

    public boolean login(String inputEmail, String inputPassword) {
        return email.equals(inputEmail) && password.equals(inputPassword);
    }
}
