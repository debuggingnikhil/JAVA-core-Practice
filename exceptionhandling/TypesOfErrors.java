
public class TypesOfErrors {
    public static void main(String args[]) {

        // 1. Compile-Time Error
        // Uncomment the line below to see the error
        // int a = 10

        System.out.println("Compile-Time Error example");
        System.out.println("Missing semicolon causes compilation error");

        // 2. Runtime Error
        System.out.println("\nRuntime Error Example");

        int x = 10;
        int y = 0;

        try {
            int result = x / y;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        // 3. Logical Error
        System.out.println("\nLogical Error Example");

        int num1 = 10;
        int num2 = 20;

        // Wrong logic: subtraction instead of addition
        int result = num1 - num2;

        System.out.println("Expected result: 30");
        System.out.println("Actual result: " + result);

    }
}
