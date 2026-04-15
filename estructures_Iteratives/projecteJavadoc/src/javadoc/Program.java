package javadoc;
/**
 * Classe utilitària amb mètodes matemàtics estàtics.
 * Aquesta classe no utilitza entrada per teclat.
 * Conté diversos mètodes per operar amb dos nombres.
 */
public class Program {
    /**
     * Suma dos nombres enters.
     */
    public static int suma(int a, int b) {
        return a + b;
    }
    /**
     * Calcula el producte de dos nombres enters.
     */
    public static int producte(int a, int b) {
        return a * b;
    }
    /**
     * Determina quin dels dos nombres és més gran.
     */
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }
}
