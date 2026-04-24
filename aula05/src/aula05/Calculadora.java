package aula05;

public class Calculadora {
	public static int somar(int x, int y) {
		
		int resultadoSoma = x + y;
		return resultadoSoma;
	}
	
	public static void main(String[] args) {
		
		
		System.out.println("Resultado: " + somar(10,20));
		System.out.println("Resultado: " + somar(5,20));
		System.out.println("Resultado: " + somar(2,3));
		System.out.println("Resultado: " + somar(690,587));
		
	
	}

}
