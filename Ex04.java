package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

4. Crie `ehPositivo(int numero)` retornando boolean.
*/
public class Ex04 {
    static boolean ehPositivo(int numero){
        return numero >= 0;
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe um número: ");
        int numero = entrada.nextInt();

        if(ehPositivo(numero)){
            System.out.println("O número é positivo!");
        }else{
            System.out.println("O número é negativo!");
        }
    }
}
