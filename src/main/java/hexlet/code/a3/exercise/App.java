package hexlet.code.a3.exercise;

public class App {
    public static void main(String[] args) {
        SafetyList safetyList = new SafetyList();

        ListThread thread1 = new ListThread(safetyList);
        ListThread thread2 = new ListThread(safetyList);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("List size: " + safetyList.getSize());
    }
}
