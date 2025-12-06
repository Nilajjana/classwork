interface Shape 
{
    void draw();
}
class Circle implements Shape 
{
    @Override
    public void draw() 
    {
        System.out.println("Drawing a Circle.");
    }
}
class Square implements Shape 
{
    @Override
    public void draw() 
    {
        System.out.println("Drawing a Square.");
    }
}
public class ShapeDemo 
{
    public static void main(String[] args) 
    {
        Shape myCircle = new Circle();
        Shape mySquare = new Square();
        myCircle.draw();  
        mySquare.draw();  
    }
}
