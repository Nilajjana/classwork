class ThreadLifecycle extends Thread {
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " is RUNNING.");
            Thread.sleep(2000); // Moves to TIMED_WAITING
            synchronized (this) {
                this.wait(); // Moves to WAITING
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }
        System.out.println(Thread.currentThread().getName() + " is TERMINATED.");
    }

    public static void main(String[] args) {
        ThreadLifecycle thread = new ThreadLifecycle();

        // NEW State: Before calling start()
        System.out.println("Thread State: " + thread.getState()); // NEW

        thread.start(); // Moves to RUNNABLE

        // Give some time for the thread to start
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Thread State after start(): " + thread.getState()); // RUNNABLE or TIMED_WAITING

        // Checking BLOCKED state
        synchronized (thread) {
            System.out.println("Thread State when trying to acquire lock: " + thread.getState()); // BLOCKED (if locked)
            thread.notify(); // Wakes up the waiting thread
        }

        // Give time for thread to terminate
        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Thread State after completion: " + thread.getState()); // TERMINATED
    }
}
