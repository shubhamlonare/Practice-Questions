//9)Accept 3 numbers and find largest number using if statement only.

import java.util.Scanner;

public class Example9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println("Largest number is: " + a);
        }

        if (b > a && b > c) {
            System.out.println("Largest number is: " + b);
        }

        if (c > a && c > b) {
            System.out.println("Largest number is: " + c);
        }
    }
}
