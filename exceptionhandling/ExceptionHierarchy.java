public class ExceptionHierarchy {

    public static void main(String args[]) {

        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            System.out.println(result);
        }

        catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught");
        }

        catch (RuntimeException e) {
            System.out.println("RuntimeException caught");
        }

        catch (Exception e) {
            System.out.println("Exception caught");
        }

        System.out.println("Program completed");
    }
}
