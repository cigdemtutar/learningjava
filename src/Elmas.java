import java.util.Scanner;

public class Elmas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Basamak sayisini giriniz: ");
        int basamak = scanner.nextInt();

        // 1. Ust kisim (1'den basamak'a kadar)
        for (int i = 1; i <= basamak; i++) {
            for (int j = 0; j < basamak - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i) - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 2. Alt kisim (ortadaki en genis satir tekrarlanmasin diye basamak - 1'den baslar)
        for (int i = basamak - 1; i >= 1; i--) {
            for (int j = 0; j < basamak - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i) - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        scanner.close();
    }
}