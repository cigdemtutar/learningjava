import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sayac = 1;

        while (sc.hasNext()) {
            String satir = sc.nextLine();
            System.out.println(sayac + " " + satir);
            sayac++;
        }

        sc.close();
    }
}