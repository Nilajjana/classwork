class Vehicle {
    public void start() 
    {
        System.out.println("The vehicle is starting...");
    }
    public void fuelType() 
    {
        System.out.println("Generic fuel type.");
    }
}
class ElectricVehicle extends Vehicle 
{
    @Override
    public void start() 
    {
        System.out.println("Electric vehicle starting silently...");
    }
    @Override
    public void fuelType() 
    {
        System.out.println("This vehicle runs on electricity.");
    }
}
class PetrolVehicle extends Vehicle 
{
    @Override
    public void start() 
    {
        System.out.println("Petrol vehicle starting with engine noise...");
    }
    @Override
    public void fuelType() 
    {
        System.out.println("This vehicle runs on petrol.");
    }
}
public class VehicleSystem 
{
    public static void main(String[] args) 
    {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new ElectricVehicle();
        vehicles[1] = new PetrolVehicle();
        vehicles[2] = new ElectricVehicle();
        vehicles[3] = new PetrolVehicle();
        System.out.println("Displaying Vehicle Information:");
        for (Vehicle vehicle : vehicles) 
        {
            vehicle.start();   
            vehicle.fuelType();
            System.out.println(); 
        }
    }
}
