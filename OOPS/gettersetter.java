import java.util.*;

public class gettersetter {
    public static void main(String args[]) {
        pen p1 = new pen();
        p1.setcolor("yellow");
        p1.settip(1);
        System.out.println(p1.getcolor());
        System.out.println(p1.gettip());

    }
}

class pen {
    private String color;
    private int tip;

    String getcolor() {
        return this.color;
    }

    int gettip() {
        return this.tip;
    }

    void setcolor(String newColor) {
        color = newColor;
    }

    void settip(int tip) {
        this.tip = tip;
    }
}
