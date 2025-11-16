import java.util.Scanner;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class WeekdayGenerator {

    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Enter a number: ");
        int userNumber = scanner.nextInt();

        
        scanner.close();

       
        int randomDay = (userNumber % 7) + 1;

        String weekday = getWeekdayName(randomDay);

       
        System.out.println("The generated number is: " + randomDay);
        System.out.println("The corresponding weekday is: " + weekday);
    }

    
    private static String getWeekdayName(int dayNumber) {
        String[] weekdays = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

        
        if (dayNumber >= 1 && dayNumber <= 7) {
            return weekdays[dayNumber - 1];
        } else {
            return "Invalid day number";
        }
    }
}