import java.util.*;

public class Ejercicio22{
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    public static void main(String[] args) {
        System.out.println("Dime tu nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Nombre: " + nombre);
        System.out.println();

        Random rand = new Random();
        int edad = rand.nextInt(18, 66);
        System.out.println("Edad: " + edad);
        System.out.println();

        double altura = rand.nextDouble(1.50,2.00);
        String d2decimales = String.format("%.2f", (altura));
        System.out.println("Altura: " + d2decimales);
    }
}