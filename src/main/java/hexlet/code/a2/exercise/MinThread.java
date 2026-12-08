package hexlet.code.a2.exercise;

import java.util.logging.Logger;

public class MinThread extends Thread{
    private final int[] numbers;
    private int min = Integer.MAX_VALUE;
    private final Logger logger;

    public MinThread(int[] numbers) {
        this.numbers = numbers;
        this.logger = Logger.getLogger("MinThread");
    }

    @Override
    public void run() {
        logger.info("Thread " + Thread.currentThread().getName() + " started");
        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
        }
        logger.info("Thread " + Thread.currentThread().getName() + " finished");
    }

    public int getMin() {
        return min;
    }
}
