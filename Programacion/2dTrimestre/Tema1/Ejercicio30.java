import java.util.Locale;
import java.util.Scanner;

public class Ejercicio30 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce el código del pedido: ");
        String pedido = sc.nextLine();
        System.out.println();

        int guion = pedido.indexOf("-");
        String tipoPedido = pedido.substring(0, guion);
        System.out.println("Tipo de pedido: " + tipoPedido);
        System.out.println();
        
        pedido = pedido.substring(guion + 1);

        guion = pedido.indexOf("-");
        String fecha = pedido.substring(0, guion);
        System.out.println("Fecha: " + fecha);
        System.out.println();
        
        pedido = pedido.substring(guion + 1);

        guion = pedido.indexOf("-");
        String cliente = pedido.substring(0, guion);
        System.out.println("Cliente: " + cliente);
        System.out.println();
        
        String ciudad = pedido.substring(guion + 1);
        System.out.println("Ciudad: " + ciudad);
        System.out.println();
    }
}