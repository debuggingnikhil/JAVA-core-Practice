public class multilevelinheritance {
    public static void main(String args[]) {
        dog doggy = new dog();
        doggy.legs = 4;
        System.out.println(doggy.legs);

    }

}

class animal {
    String color;

    void eat() {
        System.out.println("animals eat");
    }

    void breathe() {
        System.out.println("animals breathe");
    }
}

class mammel extends animal {
    int legs;
}

class dog extends mammel {
    int breed;
}
