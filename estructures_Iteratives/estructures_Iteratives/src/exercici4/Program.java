package exercici4;
/*
 * Program.java			3.4 29/10/2025
 * 
 * Copyright 2025 Irene Varas Rodriguez
 * Plantilla per la classes Program
 *  
 */

public class Program {
/**
 * Numeros i simbolos
 * @return Escriu la seqüència ascendent dels codis 
 * @return i caràcters del codi ASCII estès
 */ 

public void writeASCII(int n1, int n2) {
	int i;
	for (i = n1; i <= n2; i++) {
		System.out.printf("%d -- %c \n", i, (char)i);
	}
}
public static void main(String[] args) {
	Program p = new Program();
	p.writeASCII(1,157);
}
}

