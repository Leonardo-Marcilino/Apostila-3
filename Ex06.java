package exerciciosFacu.java3;

/*
Nível 1 - Muito simples (1 a 10)

6. Crie `exibirIdade(String nome, int idade)` sem retorno.

O QUE APRENDI NESTE EXERCÍCIO:

1 - void significa que o método não devolve nada, ele só executa (aqui ele só imprime).
*/
public class Ex06 {
    static void exibirIdade(String nome, int idade){
        System.out.println(nome + " tem " + idade + " anos");
    }

    public static void main(String[] args){
        exibirIdade("Ana", 20);
        exibirIdade("Bruno", 32);
    }
}
