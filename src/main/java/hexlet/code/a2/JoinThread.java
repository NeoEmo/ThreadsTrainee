package hexlet.code.a2;

class JoinThread extends Thread {
    @Override
    public void run() {
        System.out.println("JoinThread: Начало работы.");
        try {
            // Имитация длительной работы потока
            Thread.sleep(3000); // Поток работает 3 секунды
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("JoinThread: Завершение работы.");
    }
}
