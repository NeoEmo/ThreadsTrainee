package hexlet.code.mock;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class TransferService {
    private static Logger logger = Logger.getLogger("TransferService");
    static void transfer(Wallet from, Wallet to) {
        synchronized (from) {
            // симулируем ответ от сервера с задержкой
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (to) {
                to.balance = to.balance + from.balance;
                from.balance = 0;
                logger.info("Transfer from " + from.getBalance() + " to " + to.getBalance());
                logger.info("Actual balance is " + to.getBalance());
            }
        }
    }
}

// Реализация, по заданию яндекс, где Deadlock невозможен, потому что переводы идут по схеме 1->2, 2->3, 3->4 итд
class TransferTest {
    private static Logger logger =  Logger.getLogger("TransferTest");
    static void main(String[] args) {
        List<Wallet> wallets = new ArrayList<Wallet>();
        for (int i = 0; i < 10; i++) {
            Wallet wallet = new Wallet();
            wallet.setBalance(250);
            wallets.add(wallet);
        }



        for (int i = 0; i < 9; i++) {
            Wallet from = wallets.get(i);
            Wallet to = wallets.get(i + 1);
            TransferThread thread1 = new TransferThread(from, to);
            TransferThread thread2 = new TransferThread(from, to);

            thread1.start();
            thread2.start();


            try {
                thread1.join();
                thread2.join();
            } catch (InterruptedException e) {
                logger.severe(Thread.currentThread().getName() + "завершился с ошибкой" + e.getMessage());
            }

        }

        System.out.println(wallets.stream().map(Wallet::getBalance).toList());
    }
}

// Реализация, где DeadLock всё же возможен
class TransferTest2 {
    private static Logger logger =  Logger.getLogger("TransferTest2");
    static void main(String[] args) {
        List<Wallet> wallets = new ArrayList<Wallet>();
        for (int i = 0; i < 10; i++) {
            Wallet wallet = new Wallet();
            wallet.setBalance(250);
            wallets.add(wallet);
        }

        for (int i = 0; i < 9; i++) {
            Wallet from = wallets.get(i);
            Wallet to = wallets.get(i + 1);
            TransferThread thread1 = new TransferThread(from, to);
            TransferThread thread2 = new TransferThread(to, from);

            thread1.start();
            thread2.start();


            try {
                thread1.join();
                thread2.join();
            } catch (InterruptedException e) {
                logger.severe(Thread.currentThread().getName() + "завершился с ошибкой" + e.getMessage());
            }

        }

        System.out.println(wallets.stream().map(Wallet::getBalance).toList());
    }
}