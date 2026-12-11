public class twostudents {
    public static void main(String args[]) {
        Student s1 = new Student();
        Student s2 = new Student();
        s1.getname("Nikhil");
        s1.getmarks(85);
        s1.getage(22);
        s2.getname("Priya");
        s2.getmarks(90);
        s2.getage(23);
        System.out.println(s1.name);
        System.out.println(s1.marks);
        System.out.println(s1.age);
        System.out.println(s2.name);
        System.out.println(s2.marks);
        System.out.println(s2.age);
        // updation of name
        s1.getname("nidhi");
        System.out.println(s1.name);
    }
}

class Student {
    String name;
    int marks;
    int age;

    void getname(String newName) {
        name = newName;
    }

    void getmarks(int newMarks) {
        marks = newMarks;
    }

    void getage(int newAge) {
        age = newAge;
    }
}
