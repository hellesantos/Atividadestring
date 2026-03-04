package aulasString;

public class Atividade01 {

	public static void main(String[] args) {

		String antes = "Tedro Tescava Teixes no Tier";
		String corrigido = antes.replaceAll("T", "P");
		
		System.out.println("Antes: " + antes + " " + "Depois: " + corrigido);

	}

}
