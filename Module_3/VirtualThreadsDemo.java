public class VirtualThreadsDemo {

    public static void main(String[] args) throws InterruptedException {

        long startTime = System.currentTimeMillis();

        for (int i = 1; i <= 100000; i++) {
            int threadNumber = i;

            Thread.startVirtualThread(() -> {
                System.out.println("Virtual Thread " + threadNumber);
            });
        }

        Thread.sleep(5000);

        long endTime = System.currentTimeMillis();

        System.out.println("Time Taken: " + (endTime - startTime) + " ms");
    }
}