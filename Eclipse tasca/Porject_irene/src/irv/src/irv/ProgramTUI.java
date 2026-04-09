package irv.scr.irv;

import java.util.Scanner;

public class ProgramTUI {

	public static void main(String[] args) {

		// Declaració de variables String
		String opcio = "";
		String nom = "";

		Scanner scanner = new Scanner(System.in);

		// Bucle del menú
		while (!opcio.equals("2")) {

			// Estructura del menú
			System.out.println("MENÚ");
			System.out.println("1. Escriure nom");
			System.out.println("2. Sortir");
			System.out.print("Opció: ");

			opcio = scanner.nextLine();

			// Condicionals
			if (opcio.equals("1")) {
				System.out.print("Introdueix el teu nom: ");
				nom = scanner.nextLine();
				System.out.println("Nom guardat!");

			} else if (opcio.equals("2")) {
				System.out.println("Adeu!");

			} else {
				System.out.println("Opció incorrecta.");
			}

			System.out.println();
		}

		scanner.close();
	}
}
