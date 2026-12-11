public class copy {
    public static void main(String args[]) {
        student s1 = new student();
        s1.name = "nikhil";
        s1.roll = 55;
        s1.password = "abcd";
        s1.marks[0] = 85;
        s1.marks[1] = 90;
        s1.marks[2] = 95;
        student s2 = new student(s1);
        s2.password = "xyz";
        s1.marks[2] = 100;
        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i] + " ");
        }

    }
}

class student {
    String name;
    int roll;
    String password;
    int marks[];

    student() {
        marks = new int[3];
    }

    student(student s1) {
        this.name = s1.name;
        this.roll = s1.roll;
        this.marks = s1.marks;
        marks=new int[3];

    }
}