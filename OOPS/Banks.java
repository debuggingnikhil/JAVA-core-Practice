import java.util.*;

public class Banks {
    public static void main(String args[]) {
        Account a1 = new Account();
        a1.setname("nikhil");
        a1.setbalance(100000);
        a1.deposit(500000);
        a1.withdraw(200000);
        System.out.println(a1.name);
        System.out.println(a1.balance);
    }
}

class Account {
    String name;
    double balance;

    void setname(String newName) {
        name = newName;
    }

    void setbalance(double newBalance) {
        balance = newBalance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("total amount deposited = " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("total amount withdrawn = " + amount);
        } else {
            System.out.println("insufficient balance");
        }
    }
}
