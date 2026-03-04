package aulasString;

import java.util.Scanner;

public class Atividade03 {

	public static void main(String[] args) {
		//variáveis
				String texto;
				// Entrada de dados
				Scanner ler = new Scanner(System.in);
					
				System.out.println("Escreva a frase correta");
				texto = ler.nextLine();
						
				ler.close();
				
				String palavra2 = "pedro pescava peixes no pier";
				
				if (texto.equals(palavra2) ) {
					
					System.out.println("X!");
				}
				
			

	}

}
