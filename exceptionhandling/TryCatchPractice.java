
public class TryCatchPractice {

    public static void main(String args[]) {

        int[] numbers = { 10, 20, 30 };

        try {
            System.out.println(numbers[0]);
            System.out.println(numbers[5]);
            System.out.println("This statement will not execute");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
            System.out.println(e.getMessage());
        }

        System.out.println("Application is running");
    }
}
