package ex014;

import java.util.Arrays;

public class Vetor04 {

    public static void main(String[] args) {

        int vetor[] = {3, 7, 5, 1, 10};

        for (int v: vetor) {

            System.out.println(v + "");
        }

        int pos = Arrays.binarySearch(vetor, 1);

        System.out.println("Encontrei o valor na posição " + pos);
    }
}
