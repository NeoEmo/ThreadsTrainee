package hexlet.code.a3.exercise;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class AppTest {
    private static SafetyList list;

    @BeforeEach
    void beforeAll() {
        list = new SafetyList();
    }

    @RepeatedTest(value = 3)
    void testThreadSafetys() throws InterruptedException {

        Thread thread1 = new Thread(new ListThread(list));
        Thread thread2 = new Thread(new ListThread(list));
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        assertThat(list.getSize()).isEqualTo(2000);
    }

    @Test
    void testAddFromManyThreadsWithoutPauses() throws InterruptedException {
        int threadsCount = 8;
        int perThread = 5000;
        CountDownLatch start = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int t = 0; t < threadsCount; t++) {
            int offset = t * perThread;
            Thread thread = new Thread(() -> {
                try {
                    start.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                for (int i = 0; i < perThread; i++) {
                    list.add(offset + i);
                }
            });
            threads.add(thread);
            thread.start();
        }

        start.countDown();
        for (Thread thread : threads) {
            thread.join();
        }

        int expected = threadsCount * perThread;
        assertThat(list.getSize())
                .as("метод add() должен выполняться только одним потоком одновременно, иначе добавления теряются")
                .isEqualTo(expected);

        Set<Integer> values = new HashSet<>();
        for (int i = 0; i < expected; i++) {
            values.add(list.get(i));
        }
        assertThat(values)
                .as("каждый добавленный элемент должен попасть в лист ровно один раз")
                .hasSize(expected);
    }
}
