public class abstraction {
    public static void main(String args[]) {
        SBI s = new SBI();
        HDFC h = new HDFC();
        s.interest_rate();
        h.interest_rate();

        s.display();
        h.display();

    }
}

abstract class bank {
    abstract void interest_rate();

    void display() {
        System.out.println("Bank details");
    }
}

class SBI extends bank {
    void interest_rate() {
        System.out.println("the interest rate is 7%");
    }
}

class HDFC extends bank {
    void interest_rate() {
        System.out.println("the interest rate is 8%");
    }
}
