import java.util.Scanner;

public class CondicionalesSwitch {

    public static void main(String[] args) {
        int dia = 5;

        switch (dia){
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            default:
                System.out.println("Otro día");
        }

        System.out.println("Ingrese una Bedida");
        Scanner scanner = new Scanner(System.in);
        String producto = scanner.nextLine();
        int  stock = 2;

        switch (producto.trim().toUpperCase()){
            case  "BEBIDA":
                if (stock > 10) {
                    System.out.println("Stock Alto");
                } else if (stock>=5 && stock <= 10) {
                    System.out.println("Stock Moderado");
                }
                else {
                    System.out.println("Stock bajo");
                }
                break;
            case "POSTRE":
                if (stock < 3){
                    System.out.println("Necesita Reposicion");
                }
                break;

            default:
                System.out.println("Producto No Registrado");
        }
    }
}
