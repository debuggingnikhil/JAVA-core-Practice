public class Constructor {
    public static void main(String args[]){
        Student s1=new Student();

        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.marks);
    }
}
    class Student{
        String name;
        int age;
        int marks;
    
        Student(){
            name="nikhil";
            age=22;
            marks=85;
        }
}


