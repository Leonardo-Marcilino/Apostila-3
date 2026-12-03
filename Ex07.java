package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

7. Crie `quadrado(double n)` retornando n ao quadrado.
*/
public class Ex07 {
    static double quadrado(double n){
        return n * n;
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe um número: ");
        double numero = entrada.nextDouble();

        System.out.println("O quadrado é " + quadrado(numero));
    }
}
