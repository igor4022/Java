package ex009;

import java.util.Scanner;

public class ProgamaMedia {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Dígite suas 2 notas:");

        System.out.print("Primeira Nota...");
        float n1 = teclado.nextFloat();
        System.out.print("Segunda Nota...");
        float n2 = teclado.nextFloat();
        float m =(n1 + n2) / 2;

        System.out.println("Sua média foi " + m);

        if (m > 9) {
            System.out.println("Parabéns, pequeno gafanhoto! ");
        }

    }
}
