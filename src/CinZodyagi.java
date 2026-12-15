import java.util.Scanner;

public class CinZodyagi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Doğum yılınızı giriniz: ");
        int yil = scanner.nextInt();

        String[] burclar = {"Maymun", "Horoz", "Köpek", "Domuz", "Fare", "Öküz",
                "Kaplan", "Tavşan", "Ejderha", "Yılan", "At", "Koyun"};

        System.out.println("Çin Zodyağı burcunuz: " + burclar[yil % 12]);

        scanner.close();
    }
}