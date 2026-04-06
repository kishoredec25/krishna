public class App {
    public static void main(String[] args) {
        System.out.println("Java CI/CD Application Started...");
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(5000);
                System.out.println("Hello from Java CI/CD Pipeline!");
            } catch (InterruptedException e) {
                // Restore interrupted status and exit the loop
                Thread.currentThread().interrupt(); 
                System.out.println("Pipeline interrupted, shutting down...");
            }
        }
    }
}
