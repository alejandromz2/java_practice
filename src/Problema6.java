import java.util.Scanner;

public class Problema6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String claveCorrecta = "java123";
        int valorDeIntentos = 3;

        do {

            System.out.println("Ingrese una clave");
            String claveIngresada = sc.nextLine();

            if (valorDeIntentos>0 && claveIngresada.equals(claveCorrecta)){
                System.out.println("Ingresaste a tu cuenta");
                break;
            } else if (valorDeIntentos>1 && !claveIngresada.equals(claveCorrecta)) {
                System.out.println("Clave Incorrecta");
                valorDeIntentos -=1;
                System.out.println("Número de intentos disponibles: " + valorDeIntentos);
                continue;
            }
            else{
                System.out.println("Cuenta Bloqueada");
                break;
            }

        }while (valorDeIntentos>=0);



    }
}
