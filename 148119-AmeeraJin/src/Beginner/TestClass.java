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

public class TestClass {
     public static void main(String[] args) {
        
        String name = "";
        int age = 0;
        name = "Ameera Jin";
        age = 20;
        System.out.println(name + " has aged " + age + " years");
        
        // create two objects of the VariableTypes class with different states 
        VariableTypes object1 = new VariableTypes();
        object1.setID(123);
        object1.setLecturer("James Bond");
        System.out.println("ID 1 = " + object1.getID());
        System.out.println("Lecturer = " + object1.getLecturer());
        
        VariableTypes object2 = new VariableTypes();
        object2.setID(456);
        System.out.println("ID 2 = " + object2.getID());
        System.out.println("Lecturer = " + object2.getLecturer()); // Still James Bond (shared static)
    }
}
