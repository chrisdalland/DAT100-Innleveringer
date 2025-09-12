// * Lese bruttoinntekt
// * Beregne og skrive ut trinnskatt
import java.util.Scanner;

public class o1 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        System.out.println("=========================");
        System.out.print("Skriv inn bruttoinntekt: ");
        int inntekt = in.nextInt();

        int inntektOriginal = inntekt;

        // Her legger jeg inn to arrays med grense og % man skal betale
        // etter den grensen man skatteetaten har satt.
        int[] grenser = {217400, 306050, 697150, 942400, 1410750, 1410751};
        double[] satser = {0.017, 0.04, 0.137, 0.167, 0.177};

        double trinnskatt = 0.0;

        // For-løkken sier at den skal starte i slutten av rekken,
        // for så å jobbe seg nedover frem til "inntekt" er innenfor
        // en av grensene vi har satt.
        for (int i = grenser.length - 1; i >= 0; i--) {
            if (inntekt > grenser[i]) {
                trinnskatt += (inntekt - grenser[i]) * satser[i];
                inntekt = grenser[i];
            }
        }
        // her har jeg prøvd å få programmet til å beregne ordinær skatt i tillegg
        double inntektBrutto = inntektOriginal;
        double vanligSkatt = inntektBrutto * 0.22; 

        double totalSkatt = trinnskatt + vanligSkatt;

        System.out.println("Beregnet trinnskatt: " + trinnskatt + " kr");
        System.out.println("Beregnet ordinær skatt (22%): " + vanligSkatt + " kr");
        System.out.println("Total skatt: " + totalSkatt + " kr");
        in.close();
        System.out.println("=========================");
    }
}
