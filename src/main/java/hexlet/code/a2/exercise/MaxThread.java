package hexlet.code.a2.exercise;

import java.util.logging.Logger;

public class MaxThread extends Thread {
    private final int[] numbers;
    private int max = Integer.MIN_VALUE;
    private final Logger logger;

    public MaxThread(int[] numbers) {
        this.numbers = numbers;
        this.logger = Logger.getLogger("MaxThread");
    }


    @Override
    public void run() {
        logger.info("Thread " + Thread.currentThread().getName() + " started");
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        logger.info("Thread " + Thread.currentThread().getName() + " finished");
    }


    public int getMax() {
        return max;
    }
}
