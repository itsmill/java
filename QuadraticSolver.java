package Quad2;

import Quad1.QuadEquation; // Import the interface from Quad1 package

public class QuadraticSolver implements QuadEquation {

  @Override
  public void findRoots(double a, double b, double c) {
    // Calculate the discriminant (b^2 - 4ac)
    double discriminant = b * b - 4 * a * c;

    if (discriminant > 0) {
      // Two real and distinct roots
      double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
      double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
      System.out.println("Roots are real and distinct:");
      System.out.println("Root 1: " + root1);
      System.out.println("Root 2: " + root2);
    } else if (discriminant == 0) {
      // Two real and equal roots
      double root = -b / (2 * a);
      System.out.println("Roots are real and equal:");
      System.out.println("Root: " + root);
    } else {
      // Two complex roots
      double realPart = -b / (2 * a);
      double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);
      System.out.println("Roots are complex:");
      System.out.println("Root 1: " + realPart + " + " + imaginaryPart + "i");
      System.out.println("Root 2: " + realPart + " - " + imaginaryPart + "i");
    }
  }
}