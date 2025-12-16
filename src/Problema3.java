import java.util.Scanner;

public class Problema3 {
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("==== TIPOS DE RUTA ===");
            System.out.println("1. Corto (S/ 3.00)");
            System.out.println("2. Medio (S/ 5.00)");
            System.out.println("3. Largo (S/ 8.00)");
            System.out.println("Seleccione una ruta");
            int ruta = scanner.nextInt();

            // Variables Globales
            double precio;
            double descuentoFinal = 0.0;

            // Descuento de Estudiantes
            double descuentoEstudiante = 0.2;
            double descuntoAdulto = 0.3;


            switch (ruta) {
                    case 1:
                        precio = 3.00;
                        break;
                    case 2:
                        precio = 5.00;
                        break;
                    case 3:
                        precio = 8.00;
                        break;
                    default:
                        System.out.println("=== ERROR: La ruta no existe. Ingrese una ruta correcta ===");
                        return;
                }

            System.out.println("Ingrese su edad:");
            int edadPasajero = scanner.nextInt();

            if (edadPasajero < 0) {
                System.out.println("=== ERROR: Ingrese una edad valida ===");
                return;
            }

            System.out.println("¿Es estudiante?: (true/false)");
            Boolean estudiante = scanner.nextBoolean();


            // Si por alguna razón, en un futuro los descuentos de estudiante llegan
            // a superar al descuento de Adulto Mayor y este sigue siendo estudiante,
            // nos quedamos con el mayor descuento
            if (edadPasajero >= 60) {
                if (estudiante) {
                    double descuentoMayor = Math.max(descuentoEstudiante, descuntoAdulto);
                    descuentoFinal = precio - precio * descuentoMayor;
                } else {
                    descuentoFinal = precio - precio * descuntoAdulto;
                }
            } else {
                if (estudiante) {
                    descuentoFinal = precio - precio * descuentoEstudiante;
                } else
                    descuentoFinal = precio;
            }

            System.out.println("=== TU CUENTA FINAL SERIA: " + descuentoFinal + " SOLES ===");


    }
}
