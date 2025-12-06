public class mltthread extends Threads
{
    public void run(){
        try
        {
            thread.sleep(500);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
        public static void main(String args[])
        {
            TestCallRun2 t1=new TestCallRun2();
            TestCallRun2 t2=new TestCallRun2();
            t1.run();
            t2.run();
        }
    }