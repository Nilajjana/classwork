abstract class Media 
{
    protected String title;
    public Media(String title) 
    {
        this.title = title;
    }
    public abstract void play();
    public abstract void pause();
}
class Music extends Media 
{
    public Music(String title) 
    {
        super(title);
    }
    @Override
    public void play() 
    {
        System.out.println("Playing music: " + title);
    }

    @Override
    public void pause() 
    {
        System.out.println("Pausing music: " + title);
    }
    public void shuffle() 
    {
        System.out.println("Shuffling playlist for: " + title);
    }
}
class Video extends Media 
{
    public Video(String title) 
    {
        super(title);
    }
    @Override
    public void play() 
    {
        System.out.println("Playing video: " + title);
    }
    @Override
    public void pause() 
    {
        System.out.println("Pausing video: " + title);
    }
    public void fastForward() 
    {
        System.out.println("Fast-forwarding video: " + title);
    }
}
public class MediaSimulation 
{
    public static void main(String[] args) 
    {
        Media media1 = new Music("Imagine - John Lennon");
        Media media2 = new Video("Inception");
        System.out.println("Using Media references to invoke play and pause:");
        media1.play();
        media1.pause();

        media2.play();
        media2.pause();
        System.out.println("\nDemonstrating subclass-specific methods:");
        if (media1 instanceof Music) 
        {
            ((Music) media1).shuffle();
        }
        if (media2 instanceof Video) 
        {
            ((Video) media2).fastForward();
        }
    }
}