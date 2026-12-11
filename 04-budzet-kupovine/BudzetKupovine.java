package budzetkupovine;

import java.util.Scanner;

public class BudzetKupovine {

    public static void main(String[] args) {

        Scanner unos = new Scanner(System.in);

        System.out.println("Unesite cijenu artikla: ");
        double cijena = unos.nextDouble();

        System.out.println("Unesite kolicinu koju zelite da kupite: ");
        int kolicina = unos.nextInt();

        double ukupanIznos = cijena * kolicina;
        System.out.println("Ukupan iznos vaseg racuna je: " + ukupanIznos);

        if (ukupanIznos > 50) {
            System.out.println("Nemate dovoljno novca da izvrsite ovu transakciju!!!");
        } else {
            System.out.println("Imate dovoljno novca!");
        }
    }
}
