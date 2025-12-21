package ex009;

import java.util.Scanner;

public class ProgamaIdade {

    public static void main(String[] args) {

        Scanner nasci = new Scanner(System.in);

        System.out.print("Digite o ano em que você nasceu...");

        int data = nasci.nextInt();
        int ano = 2025 - data;

        if (ano >= 18) {

            System.out.println("Você é maior de idade");
        } else {

            System.out.println("Você é menor de idade");
        }
    }
}
