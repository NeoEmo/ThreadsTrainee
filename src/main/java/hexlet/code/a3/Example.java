package hexlet.code.a3;

public class Example {
    static void main(String[] args) {
        CommonResource resource = new CommonResource();

        ThreadExample thread1 = new ThreadExample(resource);
        ThreadExample thread2 = new ThreadExample(resource);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Size: " + resource.getCounter());
    }
}
