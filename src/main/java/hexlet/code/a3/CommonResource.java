package hexlet.code.a3;

import java.util.concurrent.atomic.AtomicLong;

public class CommonResource {
    private final AtomicLong counter = new AtomicLong(0);

    public void increaseCounter() {
        synchronized (this) {
            counter.incrementAndGet();
        }
    }

    public AtomicLong getCounter() {
        return counter;
    }
}
