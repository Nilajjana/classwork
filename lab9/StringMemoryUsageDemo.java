//String Memory Usage: Write a program to show how multiple references can point to the same string object in memory.
public class StringMemoryUsageDemo {
    public static void main(String[] args) {
        String str1 = "hello";
        String str2 = "hello";
        String str3 = new String("hello");
        System.out.println("str1 == str2 : " + (str1 == str2)); 
        System.out.println("str1 == str3 : " + (str1 == str3));
        System.out.println("str1.equals(str3) : " + str1.equals(str3)); 
    }
}
