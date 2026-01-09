//18) Write program to print below program
//     6    5    4   3    2   1
//     5     4    3   2   1
//     4    3   2    1
//    3    2    1
//    2   1
//    1

public class Example18 {
    public static void main(String[] args) {
        for (int i = 6; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j + "\t");
            }
            System.out.println();
        }

    }
}
