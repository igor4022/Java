package ex014;

import java.util.Arrays;

public class Vetor03 {

    public static void main(String[] args) {

        float a[] = {3, 5, 7, 10, 8};
        Arrays.sort(a);

        for (float valor: a) {
            System.out.println(valor +"");
        }
    }
}
