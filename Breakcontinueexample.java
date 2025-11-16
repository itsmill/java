import java.util.Scanner;

public class Breakcontinueexample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Using break statement:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration: " + i);
            if (i == 3) {
                System.out.println("Breaking the loop at iteration 3");
                break;
            }
        }

        System.out.println("\nUsing continue statement:");
        for (int i = 1; i <= 5; i++) {
            if (i == 2 || i == 4) {
                System.out.println("Skipping iteration " + i);
                continue;
            }
            System.out.println("Iteration: " + i);
        }

        scanner.close();
    }
}