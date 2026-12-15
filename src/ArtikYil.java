import java.util.Scanner;
public class ArtikYil {
    public static boolean artikYilmİ(int yil){
        //400 e bölünüyorsa artık yıl
        // 4 e bölünüp 100 bölünmüyorsa artık yıl
        return (yil%400==0) || (yil%4 ==0 && yil%100 !=0);
    }
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("bir yil giriniz : ");
        int yil = scanner.nextInt();
        if(artikYilmİ( yil)){
            System.out.println(yil +"bir artik yildir.366 gundur");

        }
        else {
            System.out.println(yil+"artik bir yıl degildir 365 gun");
        }
        scanner.close();

    }
}
