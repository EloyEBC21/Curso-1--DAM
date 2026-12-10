import java.util.*;

public class Ejercicio23 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        Random rand = new Random();
        double sinImpuesto = rand.nextDouble(18.00, 66.00);
        String d2decimales = String.format("%.2f", (sinImpuesto));

        System.out.println("Introduce el nombre del producto: ");
        String nombreProd = sc.nextLine();
        System.out.println();
        
        System.out.println("Nombre: " + nombreProd);
        System.out.println();

        System.out.println("Precio sin impuestos: " + d2decimales+"€");
        System.out.println();

        d2decimales = String.format("%.2f", (sinImpuesto * 1.21));
        System.out.println("Altura: " + d2decimales +"€");
    }
}