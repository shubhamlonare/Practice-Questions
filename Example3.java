//3) Write Program to read 2 numbers and print biggest number?(Using Scanner)

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("Biggest number is: " + a);
        } else {
            System.out.println("Biggest number is: " + b);
        }
    }
}
