package hexlet.code.a4.exercise;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.Arrays;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.File;
import java.nio.file.StandardOpenOption;

public class App {
    public static CompletableFuture<String> unionFiles(String path1, String path2, String finalPath) {
        CompletableFuture<String> file1 = CompletableFuture.supplyAsync(() -> readFile(path1));
        CompletableFuture<String> file2 = CompletableFuture.supplyAsync(() -> readFile(path2));

        return file1.
                thenCombine(file2, (s1, s2) -> {
                    String allInFiles = s1 + " " + s2 + "\n";

                    try {
                        Files.writeString(Path.of(finalPath), allInFiles);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    return allInFiles;
                })
                .exceptionally(ex -> {
                    System.out.println("Exception in unionFiles: " + ex.getMessage());
                    return null;
                });
    }

    private static String readFile(String path) {
        Path absolutePath = Path.of(path).toAbsolutePath().normalize();

        try {
            return Files.readString(absolutePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main(String[] args) {
        var path1 = "src/main/resources/file1.txt";
        var path2 = "src/main/resources/file2.txt";
        var path3 = "src/main/resources/dest.txt";
        String result = unionFiles(path1, path2, path3).join();
        System.out.println("Результат: " + result);
    }
}
