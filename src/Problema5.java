import java.util.Scanner;

public class Problema5 {
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);
        int numero;
        int suma = 0;
        int cantidad_numeros = 0;

        while (true) {
            System.out.println("Ingrese un número");
            numero = scan.nextInt();
            suma += numero;
            cantidad_numeros += 1;
            System.out.println("Suma: "+suma);
            System.out.println("Cantidad de Números ingresados: "+cantidad_numeros);

            if (numero == 0){
                break;
            }
        }


    }
}
