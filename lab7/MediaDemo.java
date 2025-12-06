interface Playable 
{
    void play();
    void pause();
}
class AudioPlayer implements Playable 
{
    @Override
    public void play() {
        System.out.println("Playing audio...");
    }

    @Override
    public void pause() {
        System.out.println("Audio paused.");
    }
}
class VideoPlayer implements Playable {
    @Override
    public void play() {
        System.out.println("Playing video...");
    }

    @Override
    public void pause() {
        System.out.println("Video paused.");
    }
}
public class MediaDemo 
{
    public static void playMedia(Playable p) 
    {
        p.play();
    }

    public static void main(String[] args) 
    {
        Playable audio = new AudioPlayer();
        Playable video = new VideoPlayer();
        System.out.println("Audio Player:");
        playMedia(audio);  
        System.out.println("\nVideo Player:");
        playMedia(video);
    }
}
