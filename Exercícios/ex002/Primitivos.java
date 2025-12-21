package ex002;

import java.util.Scanner;

public class Primitivos {

    public static void main(String[] args) {

        /*

        float nota = 8.5f;

        //Essa é uma das maneiras...
        // Usando a abreviação "sout" você escreve isso bem mais rapido...
        System.out.println("A nota é " + nota);

         */
        /*

        String nome = "Gustavo";
        float nota = 8.5f;

        //Essa é a segunda maneira...
        System.out.printf("A nota de %s é %.1f \n", nome, nota);
        */
       /*
        String nome = "Gustavo";
        float nota = 8.5f;

        //Essa é a terceira maineira...
        //Essa é uma outra maneira de se escrever trocando "printtf" por "format"...
        System.out.format("A nota de %s é %.1f \n", nome, nota);

        */

        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite o nome do aluno...");
        String nome = teclado.nextLine();
        System.out.print("Digite a nota do aluno...");
        float nota = teclado.nextFloat();

        System.out.format("A nota de %s é %.1f \n", nome, nota);
    }
}