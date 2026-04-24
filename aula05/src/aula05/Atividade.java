package aula05;

public class Atividade {
	
    public static int somar(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // Exemplo com valores fixos
        int num1 = 10;
        int num2 = 20;

        System.out.printf("A soma de %d e %d é: %d%n", num1, num2, somar(num1, num2));
        //%d → marcador para um número inteiro (int).
        //%n → quebra de linha no formato correto para o sistema operacional (melhor que \n porque funciona no Windows,
        //Linux e Mac).
        //Essa string tem três %d, então o printf espera três valores inteiros para substituir esses marcadores.
    }
}
