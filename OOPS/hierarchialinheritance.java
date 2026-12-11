public class hierarchialinheritance {
    public static void main(String args[]) {
        fish f1 = new fish();
        f1.eat();
        f1.breath();
        f1.swings();
        f1.walk();

        mammel m1 = new mammel();
        m1.walk();

        bird b1 = new bird();
        b1.fly();
    }
}

class animals {
    String color;

    void eat() {
        System.out.println("animals can eat");
    }

    void breath() {
        System.out.println("animals can breath");
    }
}

class mammel extends animals {
    void walk() {
        System.out.println("mammels can walk");
    }
}

class fish extends mammel {
    void swings() {
        System.out.println("fish can swings");
    }
}

class bird extends fish {
    void fly() {
        System.out.println("birds can fly");
    }
}
