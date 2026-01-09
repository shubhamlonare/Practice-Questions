//14) Write a program to find out squares and cubes from 1- 10 numbers?

public class Example14 {
    public static void main(String[] args) {
        System.out.println("Number  Square  Cube");

        for (int i = 1; i <= 10; i++) {
            System.out.println(i + "       " + (i * i) + "      " + (i * i * i));
        }
    }
}
