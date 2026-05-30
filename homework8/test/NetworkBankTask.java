
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


class NetworkBankTask {

    static class Transaction {
        long id;
        long amount;
        public Transaction(long id, long amount) { this.id = id; this.amount = amount; }
    }

    private long decryptPayload(Transaction t) {
        long hash = t.id;
        for (int i = 0; i < 50; i++) {
            hash = (hash * 31) + (t.amount % 17);
        }
        return t.amount;
    }

    public Transaction[] generateTransactions(int count) {
        Transaction[] txs = new Transaction[count];
        for (int i = 0; i < count; i++) {
            txs[i] = new Transaction(i, 10);
        }
        return txs;
    }

    static class BankAccount {
        private long balance;
        private final Lock lock = new ReentrantLock();

        public BankAccount(long initialBalance) { this.balance = initialBalance; }
        public long getBalance() { return balance; }

        public void withdraw(long amount) {
            lock.lock();
            try {
                balance -= amount;
            } finally {
                lock.unlock();
            }
        }
    }

    public void processSingleThread(Transaction[] txs, BankAccount account) {
        for (Transaction tx : txs) {
            long amount = decryptPayload(tx);
            account.withdraw(amount);
        }
    }

    public void processMultiThread(Transaction[] txs, BankAccount account, int threadsCount) throws InterruptedException {
        Thread[] threads = new Thread[threadsCount];
        int chunkSize = txs.length / threadsCount;

        for (int i = 0; i < threadsCount; i++) {
            int from = i * chunkSize;
            int to   = (i == threadsCount - 1) ? txs.length : (i + 1) * chunkSize;

            threads[i] = new Thread(() -> {
                for (int j = from; j < to; j++) {
                    long amount = decryptPayload(txs[j]);
                    account.withdraw(amount);
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }
    }

    
    void testNetworkLoad() throws InterruptedException {
        int txCount = 5_000_000;
        Transaction[] txs = generateTransactions(txCount);
        long initialBalance = 100_000_000L;
        long expectedBalance = initialBalance - (txCount * 10L);

        BankAccount accSingle = new BankAccount(initialBalance);
        long startSingle = System.currentTimeMillis();
        processSingleThread(txs, accSingle);
        long timeSingle = System.currentTimeMillis() - startSingle;

        BankAccount accMulti = new BankAccount(initialBalance);
        long startMulti = System.currentTimeMillis();
        processMultiThread(txs, accMulti, 4);
        long timeMulti = System.currentTimeMillis() - startMulti;

        System.out.println("Network Single: " + timeSingle + " ms, Multi: " + timeMulti + " ms");

        
        
        
    }
}
