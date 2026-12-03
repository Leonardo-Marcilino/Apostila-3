package exerciciosFacu.java3;

import java.util.Scanner;

/*
Nível 1 - Muito simples (1 a 10)

9. Crie `saudacao(String nome)` retornando uma String pronta para imprimir.
*/
public class Ex09 {
    static String saudacao(String nome){
        return "Olá, " + nome + "! Seja bem-vindo!";
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe seu nome: ");
        String nome = entrada.nextLine();

        System.out.println(saudacao(nome));
    }
}
