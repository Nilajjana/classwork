class NumberPrinter extends Thread {
    private String threadName;

    public NumberPrinter(String name) {
        this.threadName = name;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + ": " + i);
            try {
                Thread.sleep(500); // Simulate some work (0.5 sec delay)
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        NumberPrinter thread1 = new NumberPrinter("Thread 1");
        NumberPrinter thread2 = new NumberPrinter("Thread 2");

        thread1.start();  // Start first thread
        thread2.start();  // Start second thread
    }
}
