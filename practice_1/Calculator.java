package practice_1;

public class Calculator {
    int add(int x, int y) {
        return x + y;
    }
    
    int multiply(int x, int y) {
        return x * y;
    }
    
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        int sum = calc.add(5, 3);
        int product = calc.multiply(4, 7);
        
        System.out.println(sum);
        System.out.println(product);
    }
}
