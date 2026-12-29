import java.util.concurrent.*;

class Main {
    public static void main(String[] args) throws Exception {

        int[] marks = {85, 90, 78, 88, 95};

        // Using Runnable
        Runnable r = () -> {
            int total = 0;
            for (int m : marks) {
                total += m;
            }
            System.out.println("Total using Runnable: " + total);
        };

        Thread t1 = new Thread(r);
        t1.start();
        t1.join();

        // Using Callable
        Callable<Integer> c = () -> {
            int total = 0;
            for (int m : marks) {
                total += m;
            }
            return total;
        };

        ExecutorService es = Executors.newSingleThreadExecutor();

        Future<Integer> result = es.submit(c);

        System.out.println("Total using Callable: " + result.get());

        es.shutdown();
    }
}