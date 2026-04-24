package aula02.pratica;

import java.util.Scanner;

public class maioridade {
	public static void main(String [] args) {
		//scanner para colocar dentro do sistema
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite sua idade: ");
		//variavel
		int idade = sc.nextInt();
		
		if(idade >= 18){
			System.out.print("Você é maior de idade");
		}else {
			System.out.print("Você é menor de idade ");
		}
		
		sc.close();
	}

}
