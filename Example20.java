//20) Write a program to print
//   *
//   *    *
//   *     *     *
//   *     *      *     *
//   *      *     *       *      *

public class Example20 {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {        // outer loop for rows
            for (int j = 1; j <= i; j++) {      // inner loop for stars
                System.out.print("*\t");        // tab for spacing
            }
            System.out.println();                // new line after each row
        }
    }
}
