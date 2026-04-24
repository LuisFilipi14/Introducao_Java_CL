package aula06;

public class PraticaPOO {
	
	public static void main(String[] args) {
		Aluno aluno1 = new Aluno();
		
		aluno1.nome = "Fernanda";
		aluno1.idade = 22;
		
		System.out.println(aluno1.nome);
		
		Aluno aluno2 = new Aluno();
		aluno2.idade = 18;
		
		System.out.println(aluno2.nome);
		
		aluno1.apresentar();
		aluno2.apresentar();
	
		
		Conta conta1 = new Conta();
		conta1.titular ="Ricardo";
		conta1.saldo ="123";
	
		System.out.print("Saldo Atual:" + conta1.getSaldo());
		System.out.print("Saldo Com Deposito:" + conta1.depositar(50));
	}
}
class Aluno{
	String nome;
	int idade;
	

static class Conta{
	String titular;
	private float saldo;
	
	void setSaldo(float saldo) {
		if(saldo>0) {
			this.saldo = saldo;
		}
	
	}
	float getSaldo() {
		return saldo;
	}
	
	
	float depositar(float valor) {
		return saldo + valor;
		
	}
	
	}
}


