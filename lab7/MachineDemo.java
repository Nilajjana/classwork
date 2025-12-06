//3. **Implementing an Interface in Abstract Class:**
//Define an interface `Writable` with a method `write()`. Create an abstract class `Machine` 
//that implements `Writable` but leaves `write()` abstract. Then, create a concrete class `Printer` 
//that extends `Machine` and implements `write()`. Demonstrate how abstract classes can implement interfaces.
// Define the Writable interface
interface Writable 
{
    void write();
}
abstract class Machine implements Writable 
{
 
}
class Printer extends Machine 
{
    @Override
    public void write() {
        System.out.println("Printer is writing a document.");
    }
}
public class MachineDemo {
    public static void main(String[] args) {
        Writable myPrinter = new Printer(); 
        myPrinter.write();  
    }
}
