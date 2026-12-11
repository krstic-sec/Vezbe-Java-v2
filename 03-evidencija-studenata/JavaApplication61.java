package javaapplication61;

import java.util.Scanner;

public class JavaApplication61 {

    public static void main(String[] args) {

        Scanner unos = new Scanner(System.in);

        Student s1 = new Student("Marko", 78);
        Student s2 = new Student("Ana", 44);

        System.out.println("Unesite Vase korisnicko ime: ");
        String username = unos.nextLine();

        if (provjeriUsername(username)) {
            System.out.println("Pristup odobren!");
            int[] sekunde = {12, 5, 8, 3, 9};
            System.out.println("Najbrze vrijeme pristupa je: " + najbrzaPrijava(sekunde));
            s1.prikaziInfo();
            s2.prikaziInfo();
        } else {
            System.out.println("Pristup odbijen!");
        }

        
    }

    public static boolean provjeriUsername(String provjera) {
        if (provjera.equalsIgnoreCase("admin")) {
            return true;
        } else {
            return false;
        }
    }

    public static int najbrzaPrijava(int[] vrijeme) {
        int min = vrijeme[0];
        for (int i = 0; i < vrijeme.length; i++) {
            if (min > vrijeme[i]) {
                min = vrijeme[i];

            }

        }
        return min;

    }
}
