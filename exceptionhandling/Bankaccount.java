public class Bankaccount {
    public static void main(String args[]) {
        int balance = 2000;
        int withdrawal = 5000;
        try {
            if (withdrawal > balance) {
                throw new RuntimeException("insufficient balance");
            }
            balance = balance - withdrawal;
            System.out.println("withdrawal succesful");
            System.out.println("avaiable balance " + balance);
        } catch (RuntimeException e) {
            System.out.println("transaction failed " + e.getMessage());
        }

        System.out.println("program completed");

    }
}
