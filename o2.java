import java.util.Scanner;

public class o2 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // kjører 10 runder
        for (int runde = 1; runde <= 10; runde++) {
            int poeng;

            // Jeg støtte på et problem når jeg "trodde" jeg var ferdig.
            // Så at koden bare gikk videre selv om jeg skrev ugyldig verdi, så while løkken
            // sørger for at du "blir" i samme runde om du skulle skrive feil eller ugyldig verdi
            while (true) {
                System.out.println("=========================");
            System.out.print("Skriv inn poengsum (" + runde + "/10): ");
            poeng = in.nextInt();

            if (poeng < 0 || poeng > 100) {
                System.out.println("Error, skriv inn poeng fra 0-100");
            } else {
                break;
            }
        }
            // char for at karakter skal skrive ut "F-A"
            char karakter;

            // if else løkke for alle karaktergrenser
            if (poeng < 40) {
                karakter = 'F';
                System.out.println("Karakter: " + karakter);
            } else if (poeng < 50) {
                karakter = 'E';
                System.out.println("Karakter: " + karakter);
            } else if (poeng < 60) {
                karakter = 'D';
                System.out.println("Karakter: " + karakter);
            } else if (poeng < 80) {
                karakter = 'C';
                System.out.println("Karakter: " + karakter);
            } else if (poeng < 90) {
                karakter = 'B';
                System.out.println("Karakter: " + karakter);
            } else {
                karakter = 'A';
                System.out.println("Karakter: " + karakter);
            }
        }
        in.close();
        System.out.println("==========================");
    }
}
