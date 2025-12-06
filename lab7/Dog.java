public interface Animal 
{
    void makeSound();
}
public class Dog implements Animal 
{
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}
public class Main {
    public static void main(String[] args) {
        // Create an array of Animal objects
        Animal[] animals = { new Dog(), new Dog(), new Dog() };
        
        // Loop through the array and make each animal sound
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}