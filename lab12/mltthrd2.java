class HelloThread extends Thread {
    public void run() {
        System.out.println("Hello, World!");
    }

    public static void main(String[] args) {
        HelloThread thread = new HelloThread();
        thread.start();  // Starts the thread
    }
}
