package ud5_2.maltuna.eus;

import java.util.Scanner;

public class Ariketa16 {
    public static int zatitzaileenBatura(int zenbakia) {
        int batura = 0;
        for (int i = 1; i < zenbakia; i++) {
            if (zenbakia % i == 0) batura += i;
        }
        return batura;
    }

    public static boolean daPerfektua(int zenbakia) {
        if (zenbakia <= 0) return false;
        return zatitzaileenBatura(zenbakia) == zenbakia;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Sartu zenbaki bat: ");
        int z = sc.nextInt();
        if (daPerfektua(z)) {
            System.out.println(z + " zenbaki perfektua da.");
        } else {
            System.out.println(z + " ez da zenbaki perfektua.");
        }
        sc.close();
    }
}