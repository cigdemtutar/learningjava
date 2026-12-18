import java.util.Scanner;

public class MukemmelSayi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Bir sayi giriniz (cikis icin 0):");
            int sayi = scanner.nextInt();

            if (sayi == 0) {
                System.out.println("Program sonlandirildi.");
                break;
            }

            if (sayi < 0) {
                System.out.println("Lutfen pozitif bir sayi giriniz.");
                continue;
            }

            int toplam = 0;
            // Kendisi haric en buyuk pozitif bolen en fazla sayi / 2 olabilir
            for (int i = 1; i <= sayi / 2; i++) {
                if (sayi % i == 0) {
                    toplam += i;
                }
            }

            if (toplam == sayi) {
                System.out.println("Mukemmel sayidir: " + sayi);
            } else {
                System.out.println("Mukemmel sayi degildir: " + sayi);
            }
        }

        scanner.close();
    }
}