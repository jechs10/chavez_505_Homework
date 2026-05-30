
import java.util.concurrent.atomic.AtomicLong;


class PrimeTask {

    public static boolean isPrime(long number) {
        if (number < 2) return false;
        for (long i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public long countSingleThread(long max) {
        long count = 0;
        for (long i = 2; i <= max; i++) {
            if (isPrime(i)) count++;
        }
        return count;
    }

    public long countMultiThread(long max, int threadsCount) throws InterruptedException {
        AtomicLong count = new AtomicLong(0);
        Thread[] threads = new Thread[threadsCount];
        long chunkSize = max / threadsCount;

        for (int i = 0; i < threadsCount; i++) {
            long from = i * chunkSize + 1;
            long to   = (i == threadsCount - 1) ? max : (i + 1) * chunkSize;

            threads[i] = new Thread(() -> {
                long localCount = 0;
                for (long n = from; n <= to; n++) {
                    if (isPrime(n)) localCount++;
                }
                count.addAndGet(localCount);
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        return count.get();
    }

    
    void testPrimePerformance() throws InterruptedException {
        long maxNumber = 5_000_000;
        int threads = 4;

        long startSingle = System.currentTimeMillis();
        long singleResult = countSingleThread(maxNumber);
        long timeSingle = System.currentTimeMillis() - startSingle;

        long startMulti = System.currentTimeMillis();
        long multiResult = countMultiThread(maxNumber, threads);
        long timeMulti = System.currentTimeMillis() - startMulti;

        System.out.println("Single: " + timeSingle + " ms, Multi: " + timeMulti + " ms");

        
        
        
    }
}
