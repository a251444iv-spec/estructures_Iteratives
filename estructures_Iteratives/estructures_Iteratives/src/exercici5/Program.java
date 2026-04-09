package exercici5;
/*
 * Program.java			3.5 2/11/2025
 * 
 * Copyright 2025 Irene Varas Rodriguez
 * Plantilla per la classes Program
 *  
 */

public class Program {
/**
 * @return Donats dos nombres enters positius n 1 i n 2 amb n 1 < n 2
 * @return escriu els caràcters Unicode de dins de l'interval [n 1 , n 2 ] en ordre creixent.
 */ 

public void writeUnicode(int n1, int n2) {
	int i;
	for (i = n1; i <= n2; i++) {
		System.out.printf("%d -- %c \n", i, (char)i);
	}
}
public static void main(String[] args) {
	Program p = new Program();
	p.writeUnicode(1,157);
}
}
