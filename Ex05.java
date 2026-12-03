package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

5. Crie `somar(int a, int b)` retornando a soma.
*/
public class Ex05 {
    static int somar(int a, int b){
        return a + b;
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o primeiro número: ");
        int primeiroNumero = entrada.nextInt();
        System.out.println("Informe o segundo número: ");
        int segundoNumero = entrada.nextInt();

        System.out.println("A soma é " + somar(primeiroNumero, segundoNumero));
    }
}
