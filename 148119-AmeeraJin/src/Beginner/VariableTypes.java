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
public class VariableTypes {
       // instance variable
    private int studentID;
    private String name, courseName;
    private static String lecturer;

    public static void main(String[] args) {
        lecturer = "fredrick";
        int localVariable;
        int[] myNumbers = new int[5];
        int[] anArray = {100, 200, 300, 400, 500};

        myNumbers[0] = 20;
        myNumbers[1] = 30;
        myNumbers[2] = 40;
        myNumbers[3] = 50;
        myNumbers[4] = 6;

        System.out.println("First element: " + myNumbers[0]);
        System.out.println("Second element: " + myNumbers[1]);
    }

    public void setID(int id) {
        this.studentID = id;
    }

    public int getID() {
        return studentID;
    }

    public void setLecturer(String lect) {
        lecturer = lect;
    }

    public String getLecturer() {
        return lecturer;
    }
}