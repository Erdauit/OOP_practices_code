package practice_1;

public class Student {
    private String name;
    private int age;
    
    
    
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Alice";
        s1.age = 20;
        
        Student s2 = new Student();
        s2.name = "Bob";
        s2.age = 22;
        
        System.out.println(s1.name + " is " + s1.age);
        System.out.println(s2.name + " is " + s2.age);
    }
}