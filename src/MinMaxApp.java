import java.util.Optional;
import java.util.Scanner;

/**
 * Klavyeden girilen, adedi önceden bilinmeyen negatif olmayan tam sayılar
 * (0, 1, 2, ...) içinden en büyük ve en küçük değeri bulup ekrana yazar.
 *
 * <p>Giriş, {@code q} yazılınca veya girdi akışı sona erince biter.</p>
 * <p>Gereksinim: Java 17 veya üzeri.</p>
 */
public final class MinMaxApp {

    /** Girişi sonlandıran komut. Sayı olmadığı için veriyle karışmaz. */
    private static final String EXIT_COMMAND = "q";

    private MinMaxApp() {
        // Yardımcı sınıf, örneklenemez.
    }

    public static void main(String[] args) {
        MinMaxTracker tracker = new MinMaxTracker();

        System.out.printf("Sayıları girin (0 dahil, bitirmek için '%s' yazın).%n", EXIT_COMMAND);

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.printf("%d. sayı: ", tracker.count() + 1);

                if (!scanner.hasNextLine()) {
                    System.out.println();   // Ctrl+D sonrası satır başına geç
                    break;
                }

                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;               // Boş satırları yok say
                }
                if (line.equalsIgnoreCase(EXIT_COMMAND)) {
                    break;
                }

                Optional<Long> parsed = parseLong(line);
                if (parsed.isEmpty()) {
                    System.out.printf("Hata: '%s' geçerli bir tam sayı değil.%n", line);
                    continue;
                }

                long value = parsed.get();
                if (value < 0) {
                    System.out.println("Hata: Negatif sayı girilemez.");
                    continue;
                }

                tracker.accept(value);
            }
        }

        printResult(tracker);
    }

    private static void printResult(MinMaxTracker tracker) {
        if (tracker.isEmpty()) {
            System.out.println("\nHiç sayı girilmedi.");
            return;
        }
        System.out.printf("%nGirilen sayı adedi : %d%n", tracker.count());
        System.out.printf("En büyük sayı      : %d%n", tracker.max());
        System.out.printf("En küçük sayı      : %d%n", tracker.min());
    }

    private static Optional<Long> parseLong(String text) {
        try {
            return Optional.of(Long.parseLong(text));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    /** Değerleri tek geçişte izleyerek en küçük ve en büyüğü tutar (O(1) bellek). */
    private static final class MinMaxTracker {
        private long min = Long.MAX_VALUE;
        private long max = Long.MIN_VALUE;
        private long count = 0;

        void accept(long value) {
            min = Math.min(min, value);
            max = Math.max(max, value);
            count++;
        }

        boolean isEmpty() {
            return count == 0;
        }

        long count() {
            return count;
        }

        long min() {
            requireNotEmpty();
            return min;
        }

        long max() {
            requireNotEmpty();
            return max;
        }

        private void requireNotEmpty() {
            if (isEmpty()) {
                throw new IllegalStateException("Hiç değer girilmedi.");
            }
        }
    }
}