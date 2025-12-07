import java.util.concurrent.Executors;

public class VirtualThreadsDemo {
    public static void main(String[] args) throws Exception {

        long start = System.currentTimeMillis();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 500; i++) {
                int id = i;

                executor.submit(() ->
                        System.out.println("Thread " + id +
                                " running on " + Thread.currentThread()));
            }
        }

        long end = System.currentTimeMillis();
        System.out.println("\nLaunched 500 virtual threads in " + (end - start) + " ms");
    }
}
