package vezba66;

import java.util.Scanner;

public class Vezba66 {

    public static void main(String[] args) {

        Scanner entry = new Scanner(System.in);
        int broj;
       

        System.out.println("Unesite broj kojem zelite da proverite parnost: ");
        broj = entry.nextInt();

        if (broj % 2 == 0) {
            System.out.println("Vas broj " + broj + " je paran!!!");
        } else {
            System.out.println("Vas broj " + broj + " je neparan!!!");
        }

        if (broj > 0) {
            System.out.println("Vas broj je veci od 0!!!");
        } else if (broj < 0) {
            System.out.println("Vas broj je manji od 0!!!");
        } else {
            System.out.println("Vas broj je 0!!!");
        }
        
        System.out.println("Provjeravamo da li je vas broj djeljiv sa brojem 5....");
        if ( broj % 5 == 0) {
            System.out.println("Vas broj je djeljiv sa brojem 5!!!");
        } else {
            System.out.println("Vas broj nije djeljiv sa brojem 5!!!");
        } 
        
        System.out.println("SPECIJALNI USLOV!!!");
        System.out.println("Provjeravamo djeljivost vaseg broja i sa 3 i sa 5!");
        
        if ( broj % 5 == 0 && broj % 3 == 0) {
            System.out.println("Vas broj je djeljiv i sa 3 i sa 5!!!");
        } else {
            System.out.println("Nazalost, vas broj nije djeljiv i sa 3 i sa 5!!!");
        }
        
        System.out.println("==========================================================");
        
        System.out.println("Sada kada ste smo zavrsili sa brojevima, hajde da izaberemo odredjeni dan!");
        String [] dani = { "", "ponedeljak", "utorak", "srijeda", "cetvrtak", "petak", "subota", "nedelja" };
        
        int izborDana;
        char ponovo;
        
        do {
        System.out.println("Unesite broj na skali 1-7 (u zavisnosti koji dan hocete da izaberete): ");
        izborDana = entry.nextInt();
        
        switch (izborDana) {
            case 1: 
                System.out.println("Izabrali ste "+dani[1]+"!");
                break;
            case 2: 
                System.out.println("Izabrali ste "+dani[2]+"!");
                break;
            case 3: 
                System.out.println("Izabrali ste "+dani[3]+"!");
                break;
            case 4: 
                System.out.println("Izabrali ste "+dani[4]+"!");
                break;
            case 5: 
                System.out.println("Izabrali ste "+dani[5]+"!");
                break;
            case 6: 
                System.out.println("Izabrali ste "+dani[6]+"!");
                break;
            case 7: 
                System.out.println("Izabrali ste "+dani[7]+"!");
                break;
            default: 
                System.out.println("GRESKA! Unelite ste broj koji je van skale 1-7!!!");
                
        }   
            System.out.println("==========================================================");

            System.out.println("Dosli ste do kraja!");
            System.out.println("Sada je vreme da izaberete da li hocete ponovo da pokrenete program;");
            System.out.println("Unesite d/n kao odabir za pokretanje");
            System.out.println("""
                           d - Da 
                           n - Ne""");
            ponovo = entry.next().charAt(0);
    
            
        
       

} while (izborDana < 1 || izborDana > 7 || ponovo == 'd' );
        
        System.out.println("Dosli ste do kraja!");
        System.out.println("Gasenje programa...");
    

    
    

}    
}

        
            
    

