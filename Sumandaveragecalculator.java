import java.util.Scanner;

public class Sumandaveragecalculator {

    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

       
        System.out.println("Enter 5 numbers:");

        double sum = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter number " + i + ": ");
            double number = scanner.nextDouble();
            sum += number;
        }

        
        scanner.close();

       
        double average = sum / 5;

        
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}