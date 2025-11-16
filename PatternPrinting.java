public class PatternPrinting {
   public static void main(String[] args) {
       for (int i = 1; i <= 5; i++) {
           // Print spaces for alignment
           for (int j = 1; j <= 5 - i; j++) {
               System.out.print(" ");
           }
           // Print the repeated digit for the current row
           for (int j = 1; j <= 2 * i - 1; j++) {
               System.out.print(i);
           }
           // Move to the next line
           System.out.println();
       }
   }
}