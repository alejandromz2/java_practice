public class Problema4 {
    public static void main(String[] args) {
        int [] valores = {15, 8, 40, 22, 9};

        int numero_pivote = valores[0];
        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > numero_pivote) {
                numero_pivote = valores[i];
            }
        }
        int numero = numero_pivote;

        System.out.println("Mayor: "+numero);
    }
}
