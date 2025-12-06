interface Vehicle
{
    void start();
    void stop();
}
class Car implements Vehicle 
{
    @Override
    public void start() 
    {
        System.out.println("Car is starting with ignition key.");
    }

    @Override
    public void stop() 
    {
        System.out.println("Car is stopping by applying brakes.");
    }
}
class Bicycle implements Vehicle 
{
    @Override
    public void start() 
    {
        System.out.println("Bicycle is starting by pedaling.");
    }

    @Override
    public void stop() 
    {
        System.out.println("Bicycle is stopping by applying hand brakes.");
    }
}
public class VehicleDemo 
{
    public static void main(String[] args) 
    {
        Vehicle myCar = new Car();
        Vehicle myBicycle = new Bicycle();
        System.out.println("Car Operations:");
        myCar.start();
        myCar.stop();
        System.out.println("\nBicycle Operations:");
        myBicycle.start();
        myBicycle.stop();
    }
}
