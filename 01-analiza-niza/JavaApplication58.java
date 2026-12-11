package javaapplication58;

import java.util.Arrays;
import java.util.Scanner;

public class JavaApplication58 {

    public static void main(String[] args) {
       
        Scanner unos = new Scanner (System.in);
        
        System.out.println("Unesite duzinu niza kojeg hocete da upisete u memoriju: ");
        int n = unos.nextInt();
        
        int []brojevi = new int[n];
        
        for (int i = 0; i < brojevi.length; i++) {
            System.out.println("Unesite "+(i+1)+". element niza: ");
            brojevi[i] = unos.nextInt();
        }
        System.out.println("Vas niz je: "+Arrays.toString(brojevi));
        
        int max = brojevi[0];
        
        for (int i = 1; i < brojevi.length; i++){
            if (brojevi[i] > max) {
                max = brojevi[i];
            }
        }
        System.out.println("Najveci element niza je: " +max );
        
        System.out.println("Suma svihj elemanata niza je: "+izracunajSumu(brojevi));
    

    }
    public static int izracunajSumu (int []niz) {
        int suma = 0;
        for (int i = 0; i < niz.length; i++) {
        suma += niz[i];   
        }
        return suma;
    }
}
