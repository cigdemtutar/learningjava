import java.util.Scanner;

public class UcakBileti {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Mesafeyi km türünden giriniz : ");
        double mesafe = input.nextDouble();

        System.out.print("Yaşınızı giriniz : ");
        int yas = input.nextInt();

        System.out.print("Yolculuk tipini giriniz (1 => Tek Yön , 2 => Gidiş Dönüş ): ");
        int tip = input.nextInt();

        if (mesafe <= 0 || yas <= 0 || (tip != 1 && tip != 2)) {
            System.out.println();
            System.out.println("Hatalı Veri Girdiniz !");
        } else {
            double normalTutar = mesafe * 0.10;

            // Yaş indirimi
            double yasIndirimi = 0;
            if (yas < 12) {
                yasIndirimi = normalTutar * 0.50;
            } else if (yas <= 24) {
                yasIndirimi = normalTutar * 0.10;
            } else if (yas > 65) {
                yasIndirimi = normalTutar * 0.30;
            }

            // Yaş indirimi uygulanmış fiyat
            double yasIndirimliTutar = normalTutar - yasIndirimi;

            // Gidiş-dönüş indirimi (%20) ve toplam tutar
            double toplamTutar;
            if (tip == 2) {
                toplamTutar = (yasIndirimliTutar * 0.80) * 2;
            } else {
                toplamTutar = yasIndirimliTutar;
            }

            System.out.println();
            System.out.println("Toplam Tutar = " + toplamTutar + " TL");
        }

        input.close();
    }
}