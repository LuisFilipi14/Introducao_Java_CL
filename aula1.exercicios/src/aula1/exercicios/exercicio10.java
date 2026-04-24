package aula1.exercicios;

public class exercicio10 {
	public static void main(String[]args) {
		String nome = "Luis";
		double salario = 700;
		double bonus = 200;
		double percentualImposto = 10;
		
		double salarioComBonus = salario+bonus;
		double valorImposto = salarioComBonus*(percentualImposto/100);
		double salarioFinal = salarioComBonus-valorImposto;
		
		System.out.println("-- Perfil Financeiro --");
		System.out.println("Nome: "+nome);
		System.out.println("Salario base: R$ "+salario);
		System.out.println("Bonus: R$"+bonus);
		System.out.println("Salario com Bonus: R$ "+salarioComBonus);
		System.out.println("Salario base: R$ "+valorImposto);
		System.out.println("Salario Final: R$ "+salarioFinal);
		
		
	
	}

}
