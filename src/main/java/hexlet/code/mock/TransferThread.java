package hexlet.code.mock;

import java.util.logging.Logger;

public class TransferThread extends Thread {
    private static final Logger logger = Logger.getLogger("TransferThread");
    private final Wallet from;
    private final Wallet to;

    public TransferThread(Wallet from, Wallet to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public void run() {
        logger.info("Thread " + Thread.currentThread().getName() + " started");
        TransferService.transfer(from, to);
        logger.info("Thread " + Thread.currentThread().getName() + " finished");
    }
}
