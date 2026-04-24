package aula1.exercicios;

public class exercicio6 {
	public static void main(String[] args ) {
		double valorOriginal = 150;
		double percentualDesconto = 15;
		
		double valorDesconto = (valorOriginal*percentualDesconto)/100;
		double valorFinal = (valorOriginal-valorDesconto);
		
		System.out.println("Preço do produto: R$"+valorOriginal);
		System.out.println("Percentual de desconto: R$"+percentualDesconto);
		System.out.println("valor com desconto: R$"+valorFinal);
	}

}
