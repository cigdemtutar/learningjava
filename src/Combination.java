import java.util.Scanner;

/* c(n,r) hesaplar. tam faktöriyel hesaplamak yerine çarpma ve bölmeyi sırasıyla yaparak
    taşmayı (overflow )
     */
public class Combination {
    static long combination(int n ,int r){
        if(r>n-r){
            r=n-r; // c(n,r)=c(n,n-r) olduğu için işlem sayısını azaltır
        }
        long sonuc=1;
        for(int i=1; i<=r; i++){
            sonuc = sonuc * (n - r + i) / i;
        }
        return sonuc;
    }

    static long factorial(int sayi){
        long f=1;
        for (int i=2; i<=sayi; i++ ){
            f *=i;
        }
        return f;
    }

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("n degerini girin :");
        int n= sc.nextInt();
        System.out.println("r degerini girin :");
        int r = sc.nextInt();

        if(n<0 || r<0 || r>n){
            System.out.println("hatalı giris. 0<=r<=n omalıdır");
        }
        else {
            System.out.println("C("+ n +"," + r+")=" + combination(n,r) );
        }
        if(n<=20){
            long formul= factorial(n)/factorial(r)*factorial(n-r);
            System.out.println("formulle konrol : "+formul);
        }
        sc.close();
    }


}
