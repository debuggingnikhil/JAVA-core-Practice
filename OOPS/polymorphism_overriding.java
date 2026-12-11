public class polymorphism_overriding {

    public static void main(String args[]) {
        deer d = new deer();
        d.eats();
    }
}

class animals {
    void eat() {
        System.out.println("eats everything");
    }
}

class deer extends animals {
    void eats() {
        System.out.println("eats grass");
    }
}
