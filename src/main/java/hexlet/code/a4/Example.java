package hexlet.code.a4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class Example {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // Если нам нужно просто асинхронно выполнить задачу и не нужно ничего возвращать

        // В виде лямбды передаём объект Runnable
        CompletableFuture<Void> future1 =
                CompletableFuture.runAsync(
                        () -> {
                            // Задержка имитирует длительно выполняющуюся задачу
                            try {
                                TimeUnit.SECONDS.sleep(1);
                            } catch (InterruptedException e) {
                                throw new IllegalStateException(e);
                            }
                            System.out.println("Run in separate thread");
                        });

        // Ожидаем окончания работы задачи
        future1.get();



        CompletableFuture<String> future2 =
                CompletableFuture.supplyAsync(
                        () -> {
                            // Задержка имитирует длительно выполняющуюся задачу
                            try {
                                TimeUnit.SECONDS.sleep(1);
                            } catch (InterruptedException e) {
                                throw new IllegalStateException(e);
                            }
                            return "Result of async computation";
                        });

        // Ожидаем окончания работы задачи и получаем результат
        String result = future2.get(); // "Result of async computation"
        System.out.println(result);



        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(
                        () -> {
                            try {
                                return Files.readString(Path.of("missing.txt"));
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        });

        String result2 =
                future.exceptionally(
                                ex -> {
                                    System.out.println(
                                            "Oops! We have an exception - " + ex.getMessage());
                                    return "";
                                })
                        .get();

        System.out.println(result2);



        // Комбинирование двух CompletableFuture

        // Если одна задача не зависит от другой
        // Нужно выполнить две задачи независимо одна от другой и выполнить третью,
        // когда предыдущие будут завершены

        // Задачи выполняются независимо друг от друга
        System.out.println("Retrieving weight");
        CompletableFuture<Integer> futureWeight =
                CompletableFuture.supplyAsync(
                        () -> {
                            try {
                                TimeUnit.SECONDS.sleep(1);
                            } catch (Exception e) {
                                throw new IllegalStateException(e);
                            }
                            return 100;
                        });

        System.out.println("Retrieving volume");
        CompletableFuture<Integer> futureVolume =
                CompletableFuture.supplyAsync(
                        () -> {
                            try {
                                TimeUnit.SECONDS.sleep(1);
                            } catch (Exception e) {
                                throw new IllegalStateException(e);
                            }
                            return 2;
                        });

        // выполняется после завершения первых двух
        System.out.println("Calculate density");
        CompletableFuture<Integer> futureDensity =
                futureWeight
                        .thenCombine(
                                futureVolume,
                                (weight, volume) -> {
                                    Integer density = weight / volume;
                                    return density;

                                    // Обработка исключений
                                    // Если при работе задач возникли исключения
                                    // их можно обработать в методе exceptionally
                                })
                        .exceptionally(
                                ex -> {
                                    System.out.println(
                                            "Oops! We have an exception - " + ex.getMessage());
                                    return null;
                                });

        System.out.println(futureDensity.get());
    }
}
