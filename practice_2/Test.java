package practice_2;

public class Test {
	public static void main(String[] args) {
        Person p = new Person();
        p.name = "John";	
        p.setAge(25);
        p.address = "New York";
        p.phoneNumber = "123456";
        System.out.print(p.getAge());
        
    }
}
