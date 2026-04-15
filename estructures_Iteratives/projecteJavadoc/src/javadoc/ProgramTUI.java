package javadoc;
import java.util.Scanner;
/**
 * Classe per interactuar amb l'usuari a través de la consola.
 * Demana dos nombres i aplica les funcions de Program.java.
 */
public class ProgramTUI {
    /**
     * Mètode principal que demana dos nombres i mostra resultats.
     * @param args Arguments de la línia de comandes (no s'utilitzen).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introdueix el primer nombre: ");
        int num1 = sc.nextInt();

        System.out.print("Introdueix el segon nombre: ");
        int num2 = sc.nextInt();

        int suma = Program.suma(num1, num2);
        int producte = Program.producte(num1, num2);
        int maxim = Program.max(num1, num2);

        System.out.println("Suma: " + suma);
        System.out.println("Producte: " + producte);
        System.out.println("Màxim: " + maxim);

        sc.close();
    }
}