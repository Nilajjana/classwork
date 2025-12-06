public class StringPoolDemo {
    public static void main(String[] args) {
        // String literal - stored in String pool
        String str1 = "hello";
        String str2 = "hello";
        
        // Creating a new String object - stored in heap, not in String pool
        String str3 = new String("hello");
        
        // Compare references
        System.out.println("str1 == str2 : " + (str1 == str2)); // true (same pool reference)
        System.out.println("str1 == str3 : " + (str1 == str3)); // false (different objects)
        
        // Compare values using equals()
        System.out.println("str1.equals(str3) : " + str1.equals(str3)); // true (same content)
    }
}
