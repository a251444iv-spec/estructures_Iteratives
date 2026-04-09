package exercici3;

/*
 * Program.java			3.3 29/10/2025
 * 
 * Copyright 2025 Irene Varas Rodriguez
 * Plantilla per la classes Program
 *  
 */

public class Program {

/**
 * Adds two integer numbers.
 * @return Donats dos nombre enters n 1 i n 2 amb n 1 < n 2
 * @return escriu les arrels quadrades dels nombres enters dins l'interval [n 1 , n 2 ] en ordre creixent
 */ 

public void writeSquareRoots(int n1, int n2) {
	int i;
	double arrel;
	for (i = n1; i <=n2; i++) {
		arrel = Math.sqrt(i);
		System.out.println( i + " " + arrel);
	}
}
public static void main(String[] args) {
	Program p = new Program();
	p.writeSquareRoots(2,10);
}
}

