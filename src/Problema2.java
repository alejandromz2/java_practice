import java.util.Scanner;

public class Problema2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Ingrese un puntaje: ");
        int puntaje = scan.nextInt();
        if (puntaje >= 0 && puntaje <=20){
            System.out.println("Muy Bajo");
        } else if (puntaje >=21 && puntaje <= 50) {
            System.out.println("Bajo");
        } else if (puntaje >= 51 && puntaje <= 80) {
            System.out.println("Medio");
        } else if (puntaje >= 81 && puntaje <= 100) {
            System.out.println("Alto");
        }
        else {
            System.out.println("Puntaje Invalido");
        }

    }
}
