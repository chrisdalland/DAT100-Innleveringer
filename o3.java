import java.util.Scanner;

public class o3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=========================");
        System.out.print("Skriv inn et heltall n (>0): ");
        int n = in.nextInt();

        int fakultet = 1;

        // hvis n er mindre enn n kjører programmet helt til "n"
        for (int i = 1; i<= n; i++) {
            fakultet *= i;
            // skriver ut hvert steg
            System.out.println("Steg " + i + ": " + fakultet);
        }
        
        System.out.println("Fakultet av " + n + "! = " + fakultet);

        in.close();
        System.out.println("-------------------------");
        
    }
}
