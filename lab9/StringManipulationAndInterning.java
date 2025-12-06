public class StringManipulationAndInterning {
    public static void main(String[] args) {
        // Demonstrating String interning
        String str1 = new String("hello").intern();
        String str2 = "hello";
        System.out.println("str1 == str2 : " + (str1 == str2)); // true
        
        // Reversing a string
        String original = "JavaProgramming";
        String reversed = new StringBuilder(original).reverse().toString();
        System.out.println("Reversed String: " + reversed);
        
        // Extracting a substring
        String substring = original.substring(4, 10);
        System.out.println("Substring (4,10): " + substring);
        
        // Changing case
        String upperCase = original.toUpperCase();
        String lowerCase = original.toLowerCase();
        System.out.println("Uppercase: " + upperCase);
        System.out.println("Lowercase: " + lowerCase);
    }
}