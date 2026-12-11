package javaapplication61;

  

    public class Student {

        private String ime;
        private int bodovi;

        public Student(String ime, int bodovi) {
            this.ime = ime;
            this.bodovi = bodovi;

        }

        public boolean jePolozio() {
            if (this.bodovi >= 51) {
                return true;
            } else {
                return false;
            }
        }

        public int izracunajOcjenu() {
            if (this.bodovi >= 91) {
                return 10;
            } else if (this.bodovi >= 81) {
                return 9;
            } else if (this.bodovi >= 71) {
                return 8;
            } else if (this.bodovi >= 61) {
                return 7;
            } else if (this.bodovi >= 51) {
                return 6;
            } else {
                return 5;
            }
        }

    

    public void prikaziInfo() {
        System.out.println("Student: " + this.ime + " | Bodovi: " + this.bodovi);
        if (jePolozio()) {
            System.out.println("Status: POLOZIO/LA (Ocjena: " + izracunajOcjenu() + (")"));
        } else {
            System.out.println("Status: NIJE POLOZIO/LA");
        }
        System.out.println("-------------------------");
    }
}
