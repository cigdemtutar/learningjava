import  java.util.Scanner;
public class TersUcgen {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("basamak sayısını giriniz: ");
        int basamak=scanner.nextInt();
        // satırları yukarıdan aşağıya kontrol eden  dış döngü
        for (int i=basamak; i>=1; i--){
            // sol taraftaki boşlukları bırakan döngü
            for (int j = 0; j < basamak - i; j++) {
                System.out.print(" ");
            }

            // yıldızları yazdıran döngü 2*i-1 formulü ile tek ssyıda yıldız yazdırır
            for (int k=1; k<=(2*i)-1; k++){
                System.out.print("*");
            }
            // her satır bititğinde bir alt satıra geç
            System.out.println();

        }
        scanner.close();
    }
}
