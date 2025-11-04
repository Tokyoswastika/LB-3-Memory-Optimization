package hary.pot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Main {
    // Шаблон для розбиття: все, що не є буквою або апострофом
    private static final Pattern SPLIT_PATTERN = Pattern.compile("[^A-Za-z']+");
    private static final Path FILE_PATH = Path.of("src/hary/pot/txt/harry.txt"); // Виніс шлях до файлу

    public static void main(String[] args) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        long memoryBefore = (runtime.totalMemory() - runtime.freeMemory());

        LocalDateTime start = LocalDateTime.now();

        // HashMap зазвичай швидший, ніж TreeMap (але може використовувати більше пам'яті)
        Map<String, Integer> freqMap = new HashMap<>();

        // Обробка файлу за допомогою Files.lines() (Java 8+)
        try (Stream<String> lines = Files.lines(FILE_PATH)) {
            lines.forEach(line -> {
                // Приводимо до нижнього регістру та розбиваємо рядок
                String[] words = SPLIT_PATTERN.split(line.toLowerCase(Locale.ROOT));
                for (String word : words) {
                    if (!word.isEmpty()) {
                        // Використовуємо merge для підрахунку
                        freqMap.merge(word, 1, Integer::sum);
                    }
                }
            });
        }

        // Виведення 30 найбільш вживаних слів
        freqMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey())) // Додаткове сортування за ключем для стабільності
                .limit(30)
                .forEach(e -> System.out.println(e.getKey() + " " + e.getValue()));

        LocalDateTime finish = LocalDateTime.now();

        runtime.gc();
        long memoryAfter = (runtime.totalMemory() - runtime.freeMemory());
        long memoryUsed = memoryAfter - memoryBefore;
        double memoryUsedMb = memoryUsed / (1024.0 * 1024.0);

        System.out.println("------");
        System.out.println("Execution time (ms): " + ChronoUnit.MILLIS.between(start, finish));
        System.out.println("Memory used: " + memoryUsed + " bytes (" + String.format("%.2f", memoryUsedMb) + " MB)");
    }
}