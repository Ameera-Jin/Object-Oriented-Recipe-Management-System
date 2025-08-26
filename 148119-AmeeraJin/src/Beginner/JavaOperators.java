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
public class JavaOperators {

    private static int num1, num2;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter first values for use in differnt operatios");
        num1 = input.nextInt();
        System.out.println("enter secont values for use in differnt operatios");
        num2 = input.nextInt();

        System.out.println("arithmatics operators");
        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println(num2 + " * " + num2 + " = " + (num1 * num2));
        System.out.println(num2 + " / " + num2 + " = " + (num1 / num2));
        System.out.println(num2 + " ^ " + num2 + " = " + (num1 ^ num2));
        System.out.println(num2 + " & " + num2 + " = " + (num1 & num2));

        System.out.println("combined arithmetic");
        System.out.println(num1 + "+=" + num2 + " = " + (num1 += num2));
        System.out.println(num1 + "-=" + num2 + " = " + (num1 -= num2));
        System.out.println(num1 + "*=" + num2 + " = " + (num1 *= num2));
        System.out.println(num1 + "/=" + num2 + " = " + (num1 /= num2));
        System.out.println(num1 + "&=" + num2 + " = " + (num1 &= num2));

        System.out.println("unary operations");
        System.out.println("-" + num1 + " = " + (-num1));
        System.out.println("++" + num2 + " = " + (++num2));
        System.out.println(num2 + "++" + " = " + (num2++));
        System.out.println("--" + num2 + " = " + (--num2));
        System.out.println(num2 + "--" + " = " + (num2--));
        System.out.println("!true" + " = " + (!true));
        System.out.println("!false" + " = " + (!false));

        System.out.println("comparison operations");
        System.out.println("num1!=num2 is " + (num1 != num2));
        System.out.println("num1==num2 is " + (num1 == num2));
        System.out.println("num1>num2 is " + (num1 > num2));
        System.out.println("num1<num2 is " + (num1 < num2));
        System.out.println("num1>=num2 is " + (num1 >= num2));
        System.out.println("num1<=num2 is " + (num1 <= num2));

        num1 = 2;
        num2 = 1;
        System.out.println("...Conditional/Logic/Boolean Operators...");
        System.out.println(true + " && " + true + " = " + (true && true));
        System.out.println((num1 > num2) + " && " + (num1 > num2) + " = " + ((num1 > num2) && (num1 > num2)));
        System.out.println(false + " && " + true + " = " + (false && true));
        System.out.println((num1 == num2) + " && " + (num1 > num2) + " = " + ((num1 == num2) && (num1 > num2)));
        System.out.println(false + " && " + false + " = " + (false && false));
        System.out.println((num1 == num2) + " && " + (num1 == num2) + " = " + ((num1 == num2) && (num1 == num2)));

        System.out.println("...Conditional/Logic/Boolean Operators with OR (||)...");
        System.out.println(true + " || " + true + " = " + (true || true));
        System.out.println((num1 > num2) + " || " + (num1 > num2) + " = " + ((num1 > num2) || (num1 > num2)));
        System.out.println(false + " || " + true + " = " + (false || true));
        System.out.println((num1 == num2) + " || " + (num1 > num2) + " = " + ((num1 == num2) || (num1 > num2)));
        System.out.println(false + " || " + false + " = " + (false || false));
        System.out.println((num1 == num2) + " || " + (num1 == num2) + " = " + ((num1 == num2) || (num1 == num2))); //(num1==num2) || (num1==num2)

    }
}
