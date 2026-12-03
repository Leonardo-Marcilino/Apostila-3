package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

3. Crie `dobro(int numero)` e devolva o dobro.

O QUE APRENDI NESTE EXERCÍCIO:

1 - return devolve um valor para quem chamou o método. O tipo antes do nome (int) é o tipo do que ele devolve.
*/
public class Ex03 {
    static int dobro(int numero){
        return numero * 2;
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe um número: ");
        int numero = entrada.nextInt();

        System.out.println("O dobro é " + dobro(numero));
    }
}
