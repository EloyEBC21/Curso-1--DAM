import java.util.*;
import java.lang.Math;

public class Ejercicio15{

    static Scanner sc = new Scanner (System.in).useLocale(Locale.US);
    public static void main(String[] args) {
        System.out.println("Introduce el radio del círculo:");
        double radio = sc.nextDouble();
        System.out.println("--- Resultado --- ");
        System.out.println();
        System.out.println("Radio: " + radio + " cm. ");
        System.out.println();
        System.out.println("Diámetro: " + (radio*2) + " cm. ");
        System.out.println();
        System.out.println("Longitud de la circumferencia: " + (2*Math.PI*radio) + " cm. ");
        System.out.println();
        System.out.println("Área: " + (Math.PI*Math.pow(radio,2)) + " cm. ");
    }
}