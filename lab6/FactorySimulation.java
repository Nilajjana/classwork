
class Product 
{
    public void showProductDetails() 
    {
        System.out.println("This is a general product.");
    }
}


class ElectronicProduct extends Product 
{
    @Override
    public void showProductDetails() 
    {
        System.out.println("This is an electronic product.");
    }
}
class Factory 
{
    public Product produceProduct() 
    {
        System.out.println("Factory is producing a product.");
        return new Product(); 
    }
}
class ElectronicsFactory extends Factory 
{
    @Override
    public ElectronicProduct produceProduct() 
    {  
        System.out.println("ElectronicsFactory is producing an electronic product.");
        return new ElectronicProduct(); 
    }
}

public class FactorySimulation 
{
    public static void main(String[] args) 
    {
        Factory factory1 = new Factory();
        Factory factory2 = new ElectronicsFactory();
        Product product1 = factory1.produceProduct();
        product1.showProductDetails();
        Product product2 = factory2.produceProduct();
        product2.showProductDetails(); 
    }
}
