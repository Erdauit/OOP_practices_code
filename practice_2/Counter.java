package practice_2;

public class Counter {
    static int count = 0;
    int instanceCount = 0;
    
    static void increment() {
        count++;
    }
    
    void instanceIncrement() {
        instanceCount++;
    }
    
    public static void main(String[] args) {
        Counter.count = 5;
        Counter.increment();
        System.out.println(Counter.count);
        
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        
        c1.count = 10;
        System.out.println(c2.count);
        
        c1.instanceCount = 10;
        System.out.println(c2.instanceCount);
    }
}
