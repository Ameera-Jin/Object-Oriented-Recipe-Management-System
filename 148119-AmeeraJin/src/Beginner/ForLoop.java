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
public class ForLoop {
    public static void main(String[] args) {
        int sum = 0;

        for (int var = 20; var <= 25; var++) {
            sum += var;
        }

        System.out.println("The sum of whole numbers from 20 to 25 is: " + sum);
    }
}