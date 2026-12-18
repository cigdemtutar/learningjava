import java.util.Scanner;

public class CinZodyagi {
    public static void main (String[] args)
    {
        Scanner scanner =new Scanner(System.in);
        System.out.println("dogum yilinizi girin ");
        int yil = scanner.nextInt();

        String[] burclar = {"maymun", "horoz", "kopek ", "domuz",
                "fare","okuz", "kaplan", "tavsan","ejderha","yilan","at","koyun"};
        System.out.println("cin zodyagi burcunuz : "+burclar[yil%12]);
        scanner.close();
    }
}