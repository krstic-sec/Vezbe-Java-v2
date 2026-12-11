package popustnakasi;

import java.util.Scanner;

public class PopustNaKasi {

    public static void main(String[] args) {

        Scanner unos = new Scanner(System.in);

        System.out.println("Unesite iznos Vaseg racuna: ");
        double racun = unos.nextDouble();

        if (racun >= 100) {
            racun = racun * 0.80;
        } else if (racun >= 50) {
            racun = racun * 0.90;
        } else {
            System.out.println("Nemate popust.");
        }

        System.out.println("Vas iznos za placanje je: " + racun);
    }
}
