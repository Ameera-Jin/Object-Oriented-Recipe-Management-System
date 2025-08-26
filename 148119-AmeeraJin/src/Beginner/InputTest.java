/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Beginner;

/**
 *
 * @author hp
 */
import java.util.Scanner;

public class InputTest {
 
     public static void main(String[] args){
    //variable declaration
    String firstName, middleName, lastName;
    int age;
    
         //create an onbject of the sxcaner class to access input methods
         Scanner input = new Scanner(System.in);
         
         //prompt user for input and capture the input 
         System.out.println("Enter first name");
         firstName = input.nextLine();
         
         System.out.println("Enter middle name");
         middleName = input.nextLine();
         
         System.out.println("Enter last name");
         lastName = input.nextLine();
         
         System.out.println("Enter your age(number)");
         age = input.nextInt();
         
         //output on the screen
         System.out.println();
         System.out.println( "Hi "+firstName+" "+middleName+" "+lastName);
         System.out.println("you are"+ age +"years old");
     }
    
}
