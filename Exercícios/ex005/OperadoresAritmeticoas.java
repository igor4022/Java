package ex005;

import ex000.Main;

public class OperadoresAritmeticoas {

    public static void main(String[] args) {

        System.out.println("Exemplo 1...");

        // Exemplo 1...
        int valor = 10;
        int soma = 5 + ++valor;

        System.out.println(soma);
        System.out.println(valor);

        System.out.println("Exemplo 2...");

        // Exemplo 2...
        int x = 5;
        x += 2;

        System.out.println(x);

        System.out.println("Exemplo 3...");

        // Exemplo 3...
        float v = 8.3f;
        int ar = (int) Math.floor(v);

        System.out.println(ar);

        System.out.println("Exemplo 4...");

        // Exemplo 4...
        double aleatorio = Math.random();
        int res = (int) (0 +  aleatorio * (10-0));

        System.out.println(res);
    }
}
