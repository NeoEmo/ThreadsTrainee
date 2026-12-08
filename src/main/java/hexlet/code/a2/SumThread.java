package hexlet.code.a2;

class SumThread extends Thread {
    private final int[] numbers;
    private long sum;

    SumThread(int[] numbers) {
        this.numbers = numbers;
    }

    @Override
    public void run() {
        for (int number : numbers) {
            sum += number;
        }
    }

    long getSum() {
        return sum;
    }
}
