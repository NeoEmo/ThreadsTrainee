package hexlet.code.a2.exercise;


import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;


public class App {
    private static final Logger LOGGER = Logger.getLogger("AppLogger");

    public static Map<String, Integer> getMinMax(int[] numbers) {
        MaxThread max = new MaxThread(numbers);
        MinThread min = new MinThread(numbers);

        min.start();
        max.start();

        try {
            min.join();
            LOGGER.info("Thread " + min.getName() + " joined");
            max.join();
            LOGGER.info("Thread " + max.getName() + " joined");
        } catch (InterruptedException e) {
            LOGGER.log(Level.SEVERE, "Thread was interrupted", e);
            Thread.currentThread().interrupt();
        }

        return Map.ofEntries(Map.entry("min", min.getMin()),
                Map.entry("max", max.getMax()));
    }

    static void main(String[] args) {
        int[] numbers = {10, -4, 67, 100, -100, 8};

        System.out.println(App.getMinMax(numbers)); // => {min=-100, max=100}
    }
}
