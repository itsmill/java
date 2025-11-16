// Superclass1.java
package package1;

public class Superclass1 {
    public String publicField = "Public field in Superclass1";
    protected String protectedField = "Protected field in Superclass1";
    String defaultField = "Default field in Superclass1";
    private String privateField = "Private field in Superclass1";

    public void publicMethod() {
        System.out.println("Public method in Superclass1");
    }

    protected void protectedMethod() {
        System.out.println("Protected method in Superclass1");
    }

    void defaultMethod() {
        System.out.println("Default method in Superclass1");
    }

    private void privateMethod() {
        System.out.println("Private method in Superclass1");
    }
}
c