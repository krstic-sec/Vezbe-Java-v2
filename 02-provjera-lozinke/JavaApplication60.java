package javaapplication60;

import java.util.Scanner;

public class JavaApplication60 {

    public static void main(String[] args) {
       
        Scanner unos = new Scanner(System.in);
        
        System.out.println("Unesite Vasu lozinku: ");
        String lozinka = unos.nextLine();
        
        if (provjeriLozinku(lozinka)) {
            System.out.println("Pristup odobren! Vasa lozinka je tacna!!!");
        } else {
            System.out.println("Niste unjeli tacnu lozinku!");
        }
        
        
    }
    public static boolean provjeriLozinku (String unjeta) {
        if (unjeta.equalsIgnoreCase("lozinka2026")) {
            return true;
        } else {
            return false;
        }
                
       
        
    }
}
