package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

10. Crie `parOuImpar(int numero)` retornando 'PAR' ou 'IMPAR'.
*/
public class Ex10 {
    static String parOuImpar(int numero){
        if(numero % 2 == 0){
            return "PAR";
        }else{
            return "IMPAR";
        }
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe um número: ");
        int numero = entrada.nextInt();

        System.out.println("O número é " + parOuImpar(numero));
    }
}
