// public class ExceptionDemo {
//     public static void main(String args[]) {

//         int a = 10;
//         int b = 0;

//         int result = a / b;

//         System.out.println(result);
//         System.out.println("Program completed");
//     }
// }
public class ExceptionDemo {
    public static void main(String args[]) {
        int a = 10;
        int b = 0;
        try {
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("cannot devide by zero");
        }
        System.out.println("program completed");

    }
}