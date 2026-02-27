public class AdvancedHelloJenkins {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   Jenkins CI Java Demo Project  ");
        System.out.println("=================================");

        int a = 15;
        int b = 25;

        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);

        int sum = a + b;
        int product = a * b;

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);

        // Even or Odd check
        if (sum % 2 == 0) {
            System.out.println("Sum is Even");
        } else {
            System.out.println("Sum is Odd");
        }

        System.out.println("\nPrinting numbers from 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }

        System.out.println("\nBuild executed successfully via Jenkins!");
        System.out.println("=================================");
    }
}