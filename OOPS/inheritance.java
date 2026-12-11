public class inheritance {
    public static void main(String args[]) {
        animal sharks = new animal();
        sharks.eat();
    }
}

class animal {
    String color;

    void eat() {
        System.out.println("animal eats");
    }

    void breathe() {
        System.out.println("animals breathe also");
    }
}

class fish extends animal {
    int finchs;

    void swim() {
        System.out.println("fish have finches and swings in water");
    }
}
