package hexlet.code.a2;

public class Main {



//    static void main(String[] args) {
//        Thread thread =
//                new Thread(
//                        () -> {
//                            for (int k = 0; k < 5; k++) {
//                                System.out.println("I'm not main thread");
//                                try {
//                                    Thread.sleep(1000);
//                                } catch (InterruptedException e) {
//                                    e.printStackTrace();
//                                }
//                            }
//                        });
//
//        thread.start();
//
//        for (int i = 0; i < 5; i++) {
//            System.out.println("I'm main thread");
//
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }
//    }



//    static void main(String[] args) {
//
//        Thread myThread = new MyThread();
//        myThread.start();
//
//        // Главный поток печатает пять раз, пока созданный поток работает параллельно
//        for (int u = 0; u < 5; u++) {
//            System.out.println("It is a main thread");
//
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }
//
//        // Главный поток отработал и подает побочному потоку сигнал завершиться
//        myThread.interrupt();
//    }


//    public static void main(String[] args) {
//        // Создается новый поток JoinThread
//        Thread thread = new JoinThread();
//
//        // Запускается поток
//        thread.start();
//
//        System.out.println("Основной поток: Breakpoint 1");
//
//        // Основной поток ожидает завершения потока thread
//        // Выполнение основного потока приостанавливается до тех пор, пока thread не выполнится
//        // полностью
//        try {
//            System.out.println("Основной поток: Ожидание завершения потока JoinThread...");
//            thread.join(); // Ожидание завершения потока
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        System.out.println("Основной поток: Breakpoint 2");
//    }



    public static void main(String[] args) throws InterruptedException {
        // Переменная имеет тип SumThread, иначе геттер getSum() не будет виден
        SumThread thread = new SumThread(new int[] {1, 2, 3, 4});
        thread.start();
        thread.join();

        System.out.println(thread.getSum()); // 10

        int[] numbers = new int[1001];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i;
        }

        SumThread thread2 = new SumThread(numbers);
        thread2.start();
        thread2.join();

        System.out.println(thread2.getSum()); // 500500
    }
}

