package exercici1;
/*
 * Program.java			3.1.2 29/10/2025
 * 
 * Copyright 2025 Irene Varas Rodriguez
 * Plantilla per la classes Program
 *  
 */

public class Program {
/**
 * Adds two integer numbers.
 * @return Donats dos nombres enters n 1 i n 2 amb n 1 < n 2, 
 * @return escriu per pantalla tots els nombres enters dins l’interval [n 1 , n 2 ] en ordre creixent.
 */ 

public void writeAscNumbers(int n1, int n2) {
	int i;
	for (i = n1; i <= n2; i++){
		System.out.print( i + " " );
	}
}
public static void main(String[] args) {
	System.out.print("\nAscendent For.\n\n");
	Program p = new Program();
	p.writeAscNumbers(1,10);
}
}


