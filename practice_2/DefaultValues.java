package practice_2;

public class DefaultValues {
    byte byteValue;
    short shortValue;
    int intValue;
    long longValue;
    float floatValue;
    double doubleValue;
    char charValue;
    boolean booleanValue;
    String stringValue;
    
    public static void main(String[] args) {
        DefaultValues obj = new DefaultValues();
        
        System.out.println(obj.byteValue);
        System.out.println(obj.shortValue);
        System.out.println(obj.intValue);
        System.out.println(obj.longValue);
        System.out.println(obj.floatValue);
        System.out.println(obj.doubleValue);
        System.out.println(obj.charValue);
        System.out.println(obj.booleanValue);
        System.out.println(obj.stringValue);
    }
}
