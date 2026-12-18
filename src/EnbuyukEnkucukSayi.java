import java.util.Scanner;

public class EnbuyukEnkucukSayi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int enBuyuk = Integer.MIN_VALUE;
        int enKucuk = Integer.MAX_VALUE;
        int adet = 0;

        System.out.println("Sayilari girin (bitirmek icin q yazin):");

        while (scanner.hasNextInt()) {
            int sayi = scanner.nextInt();
            adet++;

            if (sayi > enBuyuk) {
                enBuyuk = sayi;
            }
            if (sayi < enKucuk) {
                enKucuk = sayi;
            }
        }

        if (adet == 0) {
            System.out.println("Hic sayi girilmedi.");
        } else {
            System.out.println("En buyuk sayi: " + enBuyuk);
            System.out.println("En kucuk sayi: " + enKucuk);
        }
    }
}
