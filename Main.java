public class Main {
  public static void main(String[] args) {
    // Create an object of the implementing class (Quad2.QuadraticSolver)
    QuadEquation solver = new Quad2.QuadraticSolver();

    // Call the findRoots method with coefficients
    solver.findRoots(1, 4, 4); // Example equation: x^2 + 4x + 4 = 0
  }
}