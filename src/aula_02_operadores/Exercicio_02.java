package aula_02_operadores;

import java.util.Scanner;

public class Exercicio_02 {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		
		float nota1;
		float nota2;
		float nota3;
		float nota4;
		float media;
		
		System.out.print("NOTA 1: " );
		nota1 = leia.nextFloat();
		
		System.out.print("NOTA 2: " );
		nota2 = leia.nextFloat();
		
		System.out.print("NOTA 3: " );
		nota3 = leia.nextFloat();
		
		System.out.print("NOTA 4: " );
		nota4 = leia.nextFloat();

		media = (nota1 + nota2 + nota3 + nota4) / 4;
		
		System.out.println("\nMédia Final: " + media);
		
		
		
		
		
		leia.close();
		
	}

}
