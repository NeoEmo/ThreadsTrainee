package hexlet.code.a1;

class Main {
    static void main(String[] args) throws InterruptedException {
    // RACE CONDITION
        Counter counter = new Counter();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        }, "Поток 1");

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        }, "Поток 2");

        thread1.start();
        thread2.start();
        thread2.join();
        thread1.join();

        System.out.println(counter.getCounter());
    }
}
