package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

8. Crie `maiorDeDois(int a, int b)` retornando o maior.
*/
public class Ex08 {
    static int maiorDeDois(int a, int b){
        if(a > b){
            return a;
        }else{
            return b;
        }
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o primeiro número: ");
        int primeiroNumero = entrada.nextInt();
        System.out.println("Informe o segundo número: ");
        int segundoNumero = entrada.nextInt();

        System.out.println("O maior é " + maiorDeDois(primeiroNumero, segundoNumero));
    }
}
