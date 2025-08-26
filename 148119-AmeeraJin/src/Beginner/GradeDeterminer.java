/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Beginner;

import java.util.Scanner;
/**
 *
 * @author hp
 */
public class GradeDeterminer {
     public static void main(String[] args) {
        float score;
        String name, subject;
        char grade;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the name:");
        name = input.nextLine();

        System.out.println("Enter subject:");
        subject = input.nextLine();

        System.out.println("Enter score:");
        score = input.nextFloat();

        if(score >= 0 && score < 40) {
            grade = 'F';
        } else if(score >= 40 && score < 50) {
            grade = 'D';
        } else if(score >= 50 && score < 60) {
            grade = 'C';
        } else if(score >= 60 && score < 70) {
            grade = 'B';
        } else if(score >= 70 && score <= 100) {
            grade = 'A';
        } else {
            System.out.println("Invalid score entered. Score should be between 0 and 100.");
            return;
        }

        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
        System.out.println("Grade: " + grade);
    }
}
