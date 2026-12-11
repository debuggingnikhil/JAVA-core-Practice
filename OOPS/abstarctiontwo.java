public class abstarctiontwo {
    public static void main(String args[]) {
        horse h = new horse();
        h.walk();
        h.eat();
        chicken c = new chicken();
        c.eat();
        c.walk();

    }

}

abstract class animal {
    String color;

    animal() {
        color = "brown";
    }

    void eat() {
        System.out.println("animals eat");
    }

    abstract void walk();
}

class horse extends animal {
    void changecolor() {
        color = "darkbrown";
    }

    }

    void walk() {
        System.out.println("horse walk with 4 legs");
    }
}

class chicken extends animal {
    void changecolor() {
        color = "grey";
    }

    void walk() {
        System.out.println("chicken walk with 2 legs");
    }
}