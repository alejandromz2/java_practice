import java.util.Scanner;


public class Problema1 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Ingrese su nombre: ");
        String nombre = scan.nextLine();
        System.out.println("Ingrese su edad: ");
        int edad = scan.nextInt();
        System.out.println("Ingrese la nota de su primer examen: ");
        int examen1 = scan.nextInt();
        System.out.println("Ingrese la nota de su segundo examen: ");
        int examen2 = scan.nextInt();
        System.out.println("Ingrese la nota de su trabajo final: ");
        int trabajoFinal = scan.nextInt();

        double promedio = (examen1 * 0.30) + (examen2 * 0.30) + (trabajoFinal * 0.40);

        String estado = (promedio >= 11) ?  "Aprobado" : "Desaprobado";

        String comentario = (edad < 18)
                            ? "Alumno menor de edad, se recomienda acompañamiento"
                            : (estado.equals("Aprobado") ? "¡Felicitaciones!" :  "Debe reforzar sus estudios.");

        String comentario_adicional = (promedio >=10 && promedio <= 10.99)
                                      ? "El alumno está a 1 punto o menos de aprobar"
                                      : (promedio <=5) ? "Rendimiento crítico" : "";


        System.out.println("-------------------------------------");
        System.out.println("        REPORTE ACADÉMICO            ");
        System.out.println("-------------------------------------");
        System.out.println("Nombre : (" + nombre+")");
        System.out.println("Edad : (" + edad+")");
        System.out.println("Promedio final : (" + promedio+")");
        System.out.println("Estado : (" + estado +")");
        System.out.println("Comentario : (" + comentario + ")");
        System.out.println("Comentario adicional: (" + comentario_adicional + ")");
        System.out.println("-------------------------------------");




    }
}
