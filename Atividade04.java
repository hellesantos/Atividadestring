package aulasString;

import java.util.Scanner;

public class Atividade04 {

	public static void main(String[] args) {
		//Primeira parte
		
		//variáveis
		String Nome;
		// Entrada de dados
		Scanner ler = new Scanner(System.in);
		
		System.out.println("informe seu Usuário");
		Nome = ler.next();
		
		
		// processamento
		System.out.println("Você confirma? " + Nome );
		
		// Segunda parte
		
		// Informe um número
		int caractere = 0;
		System.out.println("informe um número");
		caractere = ler.nextInt();
				
		String frase = Nome;
		int tamanho = frase.length();
		System.out.println("Tamanho do nome " + tamanho);
		
		// scanner
		ler.close();
		
		// leitura
		char letra = Nome.charAt(caractere); // letra = 'a'
		System.out.println("Seu caractere: " + letra);
		
		// string
		String palavra2 = "Olá, mundo!";
		
		if (Nome.equals(palavra2) ) {
			System.out.println("As palavras são iguais!");
		}		
					else {
				System.out.println("As palavras não são iguais :C");
					
			}
		
		

	}

}
