import java.util.*;
import java.lang.Math;

public class Ejercicio16 {

    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        System.out.println("Introduce la longitud del primer cateto:");
        double cateto1 = sc.nextDouble();
        System.out.println("Introduce la longitud del segundo cateto:");
        double cateto2 = sc.nextDouble();

        System.out.println("--- Resultado ---");
        System.out.println();
        System.out.println("Primer cateto: " + cateto1);
        System.out.println();
        System.out.println("Segundo cateto: " + cateto2);
        System.out.println();
        System.out.println("Hipotenusa: " + (Math.sqrt((Math.pow(cateto1, 2) + Math.pow(cateto2, 2)))));
    }
}