package hexlet.code.a3;

public class ThreadExample  extends Thread {
    CommonResource resource;

    ThreadExample(CommonResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (long i = 0; i < 1000000000; i++) {
            resource.increaseCounter();
        }
    }
}