package practice_1;

import java.util.Scanner;

public class ScannerCloseDemo {
    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        
        System.out.print("Name please: ");
        String name = input1.nextLine();
        System.out.println("Hi " + name + "!\n");
        
        input1.close();
        System.out.println("Scanner Closed!!!\n");
        
        Scanner input2 = new Scanner(System.in);
        
        try {
            System.out.print("Enter Age\n");
            int age = input2.nextInt();
            System.out.println("Your age: " + age);
        } catch (Exception e) {
        	System.out.println("\n" + e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
    }
}

