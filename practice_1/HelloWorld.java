package practice_1;

public class HelloWorld {
    public static void main(String[] args) {
//        System.out.println("Hello, World!");
        Circle c = new Circle();
        Circle a = new Circle();
        c.radius = 5.0;
        a.radius = 2.0;
        System.out.println(c.calculateArea());
        System.out.println(a.calculateArea());
    }
}
