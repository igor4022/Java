package ex015;

public class TesteFuncao01 {

    static int soma(int a, int b) {

        int s = a + b;

        return s;
    }

    public static void main(String[] args) {

        System.out.println("Começou o progama");
        int sm = soma(5,2);
        System.out.println("A soma vale " + sm);


    }
}
