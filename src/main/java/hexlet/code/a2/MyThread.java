package hexlet.code.a2;

public class MyThread extends Thread {

    // В классе нужно переопределить метод run()
    // В методе содержится логика, которую поток будет выполнять
//    @Override
//    public void run() {
//        for (int i = 0; i < 5; i++) {
//            System.out.println("My name is MyThread");
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }
//    }

    @Override
    public void run() {

        while (!isInterrupted()) {
            System.out.println("My name is MyThread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // sleep() при прерывании сбрасывает флаг, поэтому выставляем его заново
                interrupt();
            }
        }

        System.out.println("I have been interrupted");
    }
}
