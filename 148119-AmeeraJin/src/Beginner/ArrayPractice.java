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
public class ArrayPractice {
    public static void main(String[] args) {
        String[] copyFrom = {
            "affogato", "americano", "cappuccino", "cortado", "doppio", 
            "espresso", "frappuccino", "freddo", "lungo", "macchiato", 
            "marocchino", "ristretto"
        };

        String[] copyTo = new String[7];

        System.arraycopy(copyFrom, 2, copyTo, 0, 7);

        for (String coffee : copyTo) {
            System.out.println(coffee);
        }
    }
}
