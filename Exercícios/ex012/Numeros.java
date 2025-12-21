package ex012;

import java.util.Scanner;

public class Numeros {

    public static void main(String[] args) {

        int num, soma = 0;
        Scanner teclado = new Scanner(System.in);
        String resp;

        do {
            System.out.println("Digite um número");
            num = teclado.nextInt();
            soma += num;
            System.out.println("Quer continuar? [S/N]");
            resp = teclado.next();

        } while (resp.equals("S") || resp.equals("s"));

        System.out.println("A soma de todos os valores é " + soma);
    }
}
