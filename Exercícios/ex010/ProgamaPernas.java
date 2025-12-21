package ex010;

import java.util.Scanner;

public class ProgamaPernas {

    public static void main(String[] args) {

        Scanner tec = new Scanner(System.in);
        System.out.print("Quantas pernass?");
        int perna = tec.nextInt();
        System.out.println("Isso é um(a)");

        String tipo;

        switch (perna) {
            case 1 :
                tipo = "Saci";
                break;
            case 2 :
                tipo = "Bípede";
                break;
            case 3:
                tipo = "Tripé";
                break;
            case 4 :
                tipo = "Quadrúpede";
                break;
            case 5:
                tipo = "Aranha";
                break;
            default:
                tipo = "ET";

        }

        System.out.println(tipo);
    }
}
