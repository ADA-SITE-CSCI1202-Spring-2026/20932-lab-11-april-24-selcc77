public class DynamicScalingExample {

    static class MathTask implements Runnable {
        private final int id;

        public MathTask(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            long sum = 0;
            int j = id + 1;

            for (int i = 0; i < 10_000_000; i++) {
                sum += (long) i * i * i + (long) i * j;
            }

            System.out.println("Thread " + id + " finished with result: " + sum);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Available cores: " + cores);

        long start1 = System.currentTimeMillis();

        Thread single = new Thread(new MathTask(0));
        single.start();
        single.join();

        long end1 = System.currentTimeMillis();
        System.out.println("Time with 1 thread: " + (end1 - start1) + " ms");

        long start2 = System.currentTimeMillis();

        Thread[] threads = new Thread[cores];

        for (int i = 0; i < cores; i++) {
            threads[i] = new Thread(new MathTask(i));
            threads[i].start();
        }

        for (int i = 0; i < cores; i++) {
            threads[i].join();
        }

        long end2 = System.currentTimeMillis();
        System.out.println("Time with " + cores + " threads: " + (end2 - start2) + " ms");
    }
}
