//12)Write program to continue statement in for loop

public class Example12 {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {

            if (i == 5) {
                continue; // skip 5
            }

            System.out.println(i);
        }
    }
}
