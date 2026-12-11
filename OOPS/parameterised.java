public class parameterised {
    public static void main(String args[]) {
        student s1 = new student();
        student s2 = new student("nikhil");
        student s3 = new student(54);
        System.out.println(s2.name);
        System.out.println(s3.roll);
    }

}

class student {
    String name;
    int roll;

    student() {
        System.out.println("constructor is being created...");
    }

    student(String name) {
        this.name = name;
    }

    student(int roll) {
        this.roll = roll;
    }
}
