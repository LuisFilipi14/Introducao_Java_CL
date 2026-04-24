package aula1.exercicios;

public class exercicio8 {
	public static void main(String[]args){
		int idade = 22;
		boolean temTitulo = true;
		
		boolean podeVotar = idade >= 18 && temTitulo;
		
		System.out.print("pode votar? " +podeVotar);
	}
		

}
