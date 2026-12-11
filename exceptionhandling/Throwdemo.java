
public class Throwdemo {

    public static void main(String args[]) {

        // int age = 15;

        // if (age < 18) {

        // throw new ArithmeticException("You are not eligible to vote");

        // }

        // System.out.println("You are eligible to vote");
        // }
        // }
        // public class ThrowDemo {

        // public static void main(String args[]) {

        int age = 15;

        try {

            if (age < 18) {
                throw new ArithmeticException("Not eligible to vote");
            }

            else {
                System.out.println("Eligible to vote");
            }

        }

        catch (ArithmeticException e) {

            System.out.println(e.getMessage());

        }

        System.out.println("Program completed");
    }
}
