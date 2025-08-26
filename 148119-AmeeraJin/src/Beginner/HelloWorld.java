/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
//1. package declaration(optional)
package Beginner;

/**
 *
 * @author hp
 */
//2.import statements (optional)
import java.util.Scanner;

//3.class declaratoion 
public class HelloWorld {
    
    //4. main method- enrty point of the programm
    public static void main(String[] args){
        //5. statements
        System.out.println("hello, world");
        
        //example: using scanner to take user input
        Scanner input = new Scanner(System.in);
        System.out.println("enter your name: ");
        String name = input.nextLine();
        
        System.out.println("enter your ID: ");
        int id = input.nextInt();
        
        System.out.println("enter your course name: ");
        String courseName = input.nextLine();
        
        System.out.println("welcome," + name + "!");
        
        //create two objects of the variable class with differnt states 
        VariableTypes object1 = new VariableTypes();
    } 
}
