package ex007;

public class ComparacaoSting {

    public static void main(String[] args) {

        /*

        // Exemplo 1...
        String nome1 = "Igor";
        String nome2 = "Igor";
        String nome3 = new String("Igor");
        String res;
        res = (nome1 == nome2) ? "Igual":"Diferente";

        System.out.println(res);

         */

        /*

        // Exemplo 2...
        // Você ve que ele não indentificou que o valor é o mesmo pois suas estruturas condiscionais são diferentes...
        String nome1 = "lucas";
        String nome2 = "luas";
        String nome3 = new String("Igor");
        String res;
        res = (nome1 == nome3) ? "Igual":"Diferente";

        System.out.println(res);

         */

        // Exemplo 3...
        // Usando o metado "equals" ele verifiaca os seus valores...
        String nome1 = "Igor";
        String nome2 = "Igor";
        String nome3 = new String("Igor");
        String res;
        res = (nome1.equals(nome3)) ? "Igual":"Diferente";

        System.out.println(res);
    }
}
