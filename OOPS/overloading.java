public class overloading {
    public static void main(String args[]) {
        student s1 = new student("nikhil", 54);
        student s2 = new student(52, 85);
        student s3 = new student("nikhil", 55, 85);
        System.out.print(s1.name);
        System.out.print(s1.roll);
        System.out.println(s2.roll);
        System.out.print(s2.roll);
        System.out.println(s2.marks);
        System.out.println(s3.roll);
        System.out.println(s3.name);
        System.out.println(s3.marks);
    }
}

class student {
    String name;
    int roll;
    int marks;

    student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    student(int roll, int marks) {
        this.roll = roll;
        this.marks = marks;
    }

    student(String name, int roll, int marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }
}
