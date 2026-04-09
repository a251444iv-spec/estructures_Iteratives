package exercici2;

/*
 * Program.java			3.2.2 29/10/2025
 * 
 * Copyright 2025 Irene Varas Rodriguez
 * Plantilla per la classes Program
 *  
 */

public class Program {

/**
 * Adds two integer numbers.
 * @return Donats dos nombre enters n 1 i n 2 amb n 1 < n 2 
 * @return escriu tots els nombres enters dins l’interval [n 1 , n 12 ] en ordre decreixent.
 */ 

public void writeDescNumbers(int n1, int n2) {
	int i;
	for (i = n1; i >= n2; i--){
		System.out.print( i + " " );
	}
}
public static void main(String[] args) {
	System.out.print("\n Descendent For\n\n");
	Program p = new Program();
	p.writeDescNumbers(12,1);
}
}


