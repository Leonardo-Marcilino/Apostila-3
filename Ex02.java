package exerciciosFacu.java3;

/*
Nível 1 - Muito simples (1 a 10)

2. Crie `mostrarNome(String nome)` e teste com dois nomes.

O QUE APRENDI NESTE EXERCÍCIO:

1 - Parâmetro é o valor que o método recebe entre os parênteses. Cada chamada pode mandar um valor diferente.
*/
public class Ex02 {
    static void mostrarNome(String nome){
        System.out.println("Nome: " + nome);
    }

    public static void main(String[] args){
        mostrarNome("Ana");
        mostrarNome("Bruno");
    }
}
