public class Typeconversionexample {
    public static void main(String[] args) {
       
        int intValue = 42;
        long longValue = (long) intValue;
        System.out.println("Converted int to long: " + longValue);

       
        float floatValue = 3.14f;
        double doubleValue = (double) floatValue;
        System.out.println("Converted float to double: " + doubleValue);
    }
}